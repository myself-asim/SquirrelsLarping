package gui;

import client.ServerConnection;
import client.UserSession;
import database.DBConnection;
import datatypes.DoublyLinkedList;
import datatypes.Queue;
import datatypes.Stack;
import gui.components.MyThemes;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import models.ChatMessage;

public class ChatFrame extends JFrame {

    private JPanel messagePanel;
    private JLabel roomTitle;
    private JTextField messageInput;
    private JLabel statusLabel;

    private ServerConnection connection;
    private final Queue<String> outgoingQueue = new Queue<String>(); // manual queue for outgoing messages
    private final DoublyLinkedList<ChatMessage> currentRoomMessages = new DoublyLinkedList<ChatMessage>(); // manual doubly linked list
    private final Stack<String> roomHistory = new Stack<String>(); // manual stack for room navigation

    private String currentRoomName = "General";
    private int currentRoomId = -1;
    private volatile boolean senderRunning = true;

    public ChatFrame(String loggedInUser) {

        setTitle("Larping Squirrels");
        setSize(1200, 750);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(createRoomSidebar(loggedInUser), BorderLayout.WEST);
        add(createChatPanel(), BorderLayout.CENTER);

        getContentPane().setBackground(MyThemes.CHAT_BACKGROUND);

        // Ensure rooms exist and connect to the chat server
        DBConnection.ensureDefaultRooms();
        connectToServer();
        startSenderThread();

        // Join default room
        switchRoom("General", false);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                senderRunning = false;
                if (connection != null) {
                    connection.close();
                }
            }
        });
    }

    // LEFT CHANNEL SIDEBAR
    private JPanel createRoomSidebar(String loggedInUser) {

        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(240, 0));
        sidebar.setBackground(MyThemes.CHANNEL_LIST_BACKGROUND);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBackground(MyThemes.CHANNEL_LIST_BACKGROUND);
        topPanel.setBorder(new EmptyBorder(20, 15, 10, 15));

        JLabel appName = new JLabel("Larping Squirrels");
        appName.setForeground(MyThemes.MAIN_TEXT);
        appName.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JLabel channelsLabel = new JLabel("CHANNELS");
        channelsLabel.setForeground(MyThemes.SECONDARY_TEXT);
        channelsLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        channelsLabel.setBorder(new EmptyBorder(30, 5, 12, 0));

        topPanel.add(appName);
        topPanel.add(channelsLabel);

        String[] rooms = {
                "General",
                "Programming",
                "Gaming",
                "Only For Arch Users",
                "Announcements"
        };

        for (String room : rooms) {
            JButton roomButton = new JButton(" " + room);
            roomButton.setForeground(MyThemes.SECONDARY_TEXT);
            roomButton.setBackground(MyThemes.CHANNEL_LIST_BACKGROUND);
            roomButton.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            roomButton.setHorizontalAlignment(SwingConstants.LEFT);
            roomButton.setBorder(new EmptyBorder(10, 10, 10, 10));
            roomButton.setFocusPainted(false);
            roomButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

            roomButton.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    roomButton.setBackground(MyThemes.HOVER_BACKGROUND);
                    roomButton.setForeground(MyThemes.MAIN_TEXT);
                }

                public void mouseExited(java.awt.event.MouseEvent e) {
                    roomButton.setBackground(MyThemes.CHANNEL_LIST_BACKGROUND);
                    roomButton.setForeground(MyThemes.SECONDARY_TEXT);
                }
            });

            roomButton.addActionListener(e -> switchRoom(room, true));
            topPanel.add(roomButton);
        }

        JPanel profilePanel = new JPanel(new BorderLayout());
        profilePanel.setBackground(MyThemes.SIDEBAR_LEFT_BACKGROUND);
        profilePanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel username = new JLabel(loggedInUser);
        username.setForeground(MyThemes.MAIN_TEXT);
        username.setFont(new Font("Segoe UI", Font.BOLD, 14));

        statusLabel = new JLabel("Connecting...");
        statusLabel.setForeground(MyThemes.SECONDARY_TEXT);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        JPanel userInfo = new JPanel();
        userInfo.setLayout(new BoxLayout(userInfo, BoxLayout.Y_AXIS));
        userInfo.setBackground(MyThemes.SIDEBAR_LEFT_BACKGROUND);
        userInfo.add(username);
        userInfo.add(statusLabel);

        profilePanel.add(userInfo, BorderLayout.CENTER);

        sidebar.add(topPanel, BorderLayout.NORTH);
        sidebar.add(profilePanel, BorderLayout.SOUTH);

        return sidebar;
    }

    // MAIN CHAT PANEL
    private JPanel createChatPanel() {

        JPanel chatPanel = new JPanel(new BorderLayout());
        chatPanel.setBackground(MyThemes.CHAT_BACKGROUND);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(MyThemes.CHAT_BACKGROUND);
        header.setBorder(new EmptyBorder(18, 25, 18, 25));

        roomTitle = new JLabel("# General");
        roomTitle.setForeground(MyThemes.MAIN_TEXT);
        roomTitle.setFont(new Font("Segoe UI", Font.BOLD, 19));

        JButton backButton = new JButton("Back");
        backButton.setBackground(MyThemes.SECONDARY_BUTTON);
        backButton.setForeground(MyThemes.MAIN_TEXT);
        backButton.setFocusPainted(false);
        backButton.setBorder(new EmptyBorder(8, 14, 8, 14));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> goBackRoom());

        header.add(roomTitle, BorderLayout.WEST);
        header.add(backButton, BorderLayout.EAST);

        messagePanel = new JPanel();
        messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
        messagePanel.setBackground(MyThemes.CHAT_BACKGROUND);
        messagePanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JScrollPane scrollPane = new JScrollPane(messagePanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(MyThemes.CHAT_BACKGROUND);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        JPanel inputContainer = new JPanel(new BorderLayout(10, 0));
        inputContainer.setBackground(MyThemes.CHAT_BACKGROUND);
        inputContainer.setBorder(new EmptyBorder(15, 25, 20, 25));

        messageInput = new JTextField();
        messageInput.setBackground(MyThemes.INPUT_FIELD_BACKGROUND);
        messageInput.setForeground(MyThemes.MAIN_TEXT);
        messageInput.setCaretColor(MyThemes.MAIN_TEXT);
        messageInput.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        messageInput.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(MyThemes.INPUT_FIELD_BORDER),
                new EmptyBorder(12, 15, 12, 15)
        ));

        JButton sendButton = new JButton("Send");
        sendButton.setBackground(MyThemes.PRIMARY_BUTTON);
        sendButton.setForeground(MyThemes.PRIMARY_BUTTON_TEXT);
        sendButton.setFocusPainted(false);
        sendButton.setBorder(new EmptyBorder(12, 20, 12, 20));
        sendButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        sendButton.addActionListener(e -> sendMessage());
        messageInput.addActionListener(e -> sendMessage());

        inputContainer.add(messageInput, BorderLayout.CENTER);
        inputContainer.add(sendButton, BorderLayout.EAST);

        chatPanel.add(header, BorderLayout.NORTH);
        chatPanel.add(scrollPane, BorderLayout.CENTER);
        chatPanel.add(inputContainer, BorderLayout.SOUTH);

        return chatPanel;
    }

    private void connectToServer() {
        try {
            connection = new ServerConnection();
            connection.connect("172.20.54.90", 5000, new ServerConnection.Listener() {
                @Override
                public void onMessage(String line) {
                    SwingUtilities.invokeLater(() -> handleServerMessage(line));
                }

                @Override
                public void onDisconnected() {
                    SwingUtilities.invokeLater(() -> {
                        statusLabel.setText("Disconnected");
                        statusLabel.setForeground(MyThemes.ERROR_TEXT);
                    });
                }
            });

            connection.send("AUTH|" + UserSession.getUserId() + "|" + UserSession.getUsername());
            statusLabel.setText("Online");
            statusLabel.setForeground(MyThemes.ONLINE_DOT);

        } catch (Exception e) {
            statusLabel.setText("Server offline");
            statusLabel.setForeground(MyThemes.ERROR_TEXT);
            JOptionPane.showMessageDialog(this,
                    "Could not connect to chat server on 127.0.0.1:5000.\n"
                            + "Start the server first (RunServer.sh), then login again.");
        }
    }

    private void startSenderThread() {
        Thread senderThread = new Thread(() -> {
            while (senderRunning) {
                String message = outgoingQueue.dequeue(); // manual queue

                if (message == null) {
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                    continue;
                }

                if (connection != null && connection.isConnected()) {
                    connection.send(message);
                }
            }
        });
        senderThread.setDaemon(true);
        senderThread.start();
    }

    private void switchRoom(String roomName, boolean pushHistory) {
        int roomId = DBConnection.getRoomIdByName(roomName);
        if (roomId == -1) {
            JOptionPane.showMessageDialog(this,
                    "Room not found in database: " + roomName
                            + "\nMake sure SQL Server is running and rooms exist.");
            return;
        }

        if (pushHistory && currentRoomId != -1 && !roomName.equals(currentRoomName)) {
            roomHistory.push(currentRoomName); // manual stack usage
        }

        currentRoomName = roomName;
        currentRoomId = roomId;
        roomTitle.setText("# " + roomName);

        currentRoomMessages.clear();
        renderMessages();

        if (connection != null && connection.isConnected()) {
            connection.send("JOIN|" + roomId);
        } else {
            // Offline fallback: load history directly from DB
            loadHistoryFromDatabase(roomId);
        }
    }

    private void goBackRoom() {
        if (roomHistory.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No previous room.");
            return;
        }

        String previousRoom = roomHistory.pop(); // manual stack usage
        switchRoom(previousRoom, false);
    }

    private void loadHistoryFromDatabase(int roomId) {
        DoublyLinkedList<ChatMessage> history = DBConnection.getMessagesForRoom(roomId);
        currentRoomMessages.clear();
        for (int i = 0; i < history.size(); i++) {
            currentRoomMessages.add(history.get(i));
        }
        renderMessages();
    }

    private void handleServerMessage(String line) {
        String[] parts = line.split("\\|", 4);
        String command = parts[0];

        if ("AUTH_OK".equals(command)) {
            statusLabel.setText("Online");
            statusLabel.setForeground(MyThemes.ONLINE_DOT);
            if (currentRoomId != -1 && connection != null) {
                connection.send("JOIN|" + currentRoomId);
            }
            return;
        }

        if ("JOIN_OK".equals(command)) {
            return;
        }

        if ("HISTORY".equals(command) || "MSG".equals(command)) {
            if (parts.length < 4) {
                return;
            }

            try {
                int roomId = Integer.parseInt(parts[1]);
                String sender = parts[2];
                String content = parts[3];

                if (roomId != currentRoomId) {
                    return;
                }

                ChatMessage msg = new ChatMessage(0, sender, roomId, content, "TEXT");
                currentRoomMessages.add(msg); // manual doubly linked list usage
                renderMessages();
            } catch (NumberFormatException e) {
                // ignore bad message
            }
            return;
        }

        if ("ERROR".equals(command)) {
            String error = parts.length > 1 ? parts[1] : "Unknown error";
            System.out.println("Server error: " + error);
        }
    }

    private void renderMessages() {
        messagePanel.removeAll();

        for (int i = 0; i < currentRoomMessages.size(); i++) {
            ChatMessage msg = currentRoomMessages.get(i);
            if (msg == null) {
                continue;
            }

            JLabel messageLabel = new JLabel(msg.getSenderName() + ": " + msg.getContent());
            messageLabel.setForeground(MyThemes.MAIN_TEXT);
            messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            messageLabel.setBorder(new EmptyBorder(8, 0, 8, 0));
            messagePanel.add(messageLabel);
        }

        messagePanel.revalidate();
        messagePanel.repaint();
    }

    private void sendMessage() {
        String message = messageInput.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        if (currentRoomId == -1) {
            JOptionPane.showMessageDialog(this, "No room selected.");
            return;
        }

        if (connection == null || !connection.isConnected()) {
            JOptionPane.showMessageDialog(this, "Not connected to server.");
            return;
        }

        // Enqueue outgoing message (manual queue)
        outgoingQueue.enqueue("MSG|" + currentRoomId + "|" + message.replace("|", "/"));
        messageInput.setText("");
    }
}
