package gui;

import gui.components.MyThemes;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import client.UserSession;

public class ChatFrame extends JFrame {

    private JPanel messagePanel;
    private JLabel roomTitle;
    private JTextField messageInput;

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
    }

    // LEFT CHANNEL SIDEBAR
    private JPanel createRoomSidebar(String loggedInUser) {

        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(240, 0));
        sidebar.setBackground(MyThemes.CHANNEL_LIST_BACKGROUND);

        // Top section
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

            roomButton.addActionListener(e -> {
                roomTitle.setText("# " + room);

                messagePanel.removeAll();
                messagePanel.revalidate();
                messagePanel.repaint();
            });

            topPanel.add(roomButton);
        }

        // Bottom user profile
        JPanel profilePanel = new JPanel(new BorderLayout());
        profilePanel.setBackground(MyThemes.SIDEBAR_LEFT_BACKGROUND);
        profilePanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel username = new JLabel(loggedInUser);
        username.setForeground(MyThemes.MAIN_TEXT);
        username.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel status = new JLabel("Online");
        status.setForeground(MyThemes.ONLINE_DOT);
        status.setFont(new Font("Segoe UI", Font.PLAIN, 11));

        JPanel userInfo = new JPanel();
        userInfo.setLayout(new BoxLayout(userInfo, BoxLayout.Y_AXIS));
        userInfo.setBackground(MyThemes.SIDEBAR_LEFT_BACKGROUND);

        userInfo.add(username);
        userInfo.add(status);

        profilePanel.add(userInfo, BorderLayout.CENTER);

        sidebar.add(topPanel, BorderLayout.NORTH);
        sidebar.add(profilePanel, BorderLayout.SOUTH);

        return sidebar;
    }

    // MAIN CHAT PANEL
    private JPanel createChatPanel() {

        JPanel chatPanel = new JPanel(new BorderLayout());
        chatPanel.setBackground(MyThemes.CHAT_BACKGROUND);

        // Chat header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(MyThemes.CHAT_BACKGROUND);
        header.setBorder(new EmptyBorder(18, 25, 18, 25));

        roomTitle = new JLabel("# General");
        roomTitle.setForeground(MyThemes.MAIN_TEXT);
        roomTitle.setFont(new Font("Segoe UI", Font.BOLD, 19));

        header.add(roomTitle, BorderLayout.WEST);

        // Message history
        messagePanel = new JPanel();
        messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
        messagePanel.setBackground(MyThemes.CHAT_BACKGROUND);
        messagePanel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JScrollPane scrollPane = new JScrollPane(messagePanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(MyThemes.CHAT_BACKGROUND);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        // Message input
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

    // TEMPORARY LOCAL MESSAGE DISPLAY
    private void sendMessage() {

        String message = messageInput.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        JLabel messageLabel = new JLabel(UserSession.getUsername() + ": "+ message);
        messageLabel.setForeground(MyThemes.MAIN_TEXT);
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageLabel.setBorder(new EmptyBorder(8, 0, 8, 0));

        messagePanel.add(messageLabel);

        messageInput.setText("");

        messagePanel.revalidate();
        messagePanel.repaint();
    }
    // public static void main(String[] args) {

    //     SwingUtilities.invokeLater(() -> {
    //         new ChatFrame().setVisible(true);
    //     });
    // }
}
