package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ChatFrame extends JFrame {

    Color bg = new Color(49, 51, 56);
    Color sidebar = new Color(30, 31, 34);
    Color card = new Color(43, 45, 49);
    Color input = new Color(56, 58, 64);
    Color blue = new Color(88, 101, 242);
    Color white = new Color(245, 246, 247);
    Color muted = new Color(181, 186, 193);

    JPanel messages;
    JLabel roomTitle;
    JTextField messageInput;

    public ChatFrame() {

        setTitle("Squirrel's Larping");
        setSize(1200, 750);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // LEFT SIDEBAR
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setPreferredSize(new Dimension(240, 0));
        sidebarPanel.setBackground(sidebar);
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBorder(new EmptyBorder(20, 15, 20, 15));

        JLabel appName = new JLabel("Squirrel's Larping");
        appName.setFont(new Font("Arial", Font.BOLD, 16));
        appName.setForeground(white);

        JLabel roomsLabel = sectionLabel("CHATROOMS");

        sidebarPanel.add(appName);
        sidebarPanel.add(Box.createVerticalStrut(35));
        sidebarPanel.add(roomsLabel);
        sidebarPanel.add(Box.createVerticalStrut(12));

        addRoom(sidebarPanel, "general");
        addRoom(sidebarPanel, "technology");
        addRoom(sidebarPanel, "gaming");
        addRoom(sidebarPanel, "cybersecurity");

        sidebarPanel.add(Box.createVerticalStrut(30));
        sidebarPanel.add(sectionLabel("DIRECT MESSAGES"));
        sidebarPanel.add(Box.createVerticalStrut(12));

        addRoom(sidebarPanel, "Atif Khan");
        addRoom(sidebarPanel, "Zaheer Khan");

        sidebarPanel.add(Box.createVerticalGlue());

        JLabel username = new JLabel("  Muhammad Asim");
        username.setForeground(white);
        username.setFont(new Font("Arial", Font.BOLD, 14));

        sidebarPanel.add(username);

        add(sidebarPanel, BorderLayout.WEST);

        // MAIN CHAT PANEL
        JPanel chatPanel = new JPanel(new BorderLayout());
        chatPanel.setBackground(bg);

        // CHAT HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(card);
        header.setBorder(new EmptyBorder(20, 25, 20, 25));

        roomTitle = new JLabel("# general");
        roomTitle.setForeground(white);
        roomTitle.setFont(new Font("Arial", Font.BOLD, 20));

        header.add(roomTitle, BorderLayout.WEST);

        chatPanel.add(header, BorderLayout.NORTH);

        // MESSAGE AREA
        messages = new JPanel();
        messages.setBackground(bg);
        messages.setLayout(new BoxLayout(messages, BoxLayout.Y_AXIS));
        messages.setBorder(new EmptyBorder(20, 25, 20, 25));

        JScrollPane scroll = new JScrollPane(messages);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getViewport().setBackground(bg);

        chatPanel.add(scroll, BorderLayout.CENTER);

        // MESSAGE INPUT AREA
        JPanel bottom = new JPanel(new BorderLayout(10, 0));
        bottom.setBackground(bg);
        bottom.setBorder(new EmptyBorder(15, 20, 20, 20));

        messageInput = new JTextField();
        messageInput.setBackground(input);
        messageInput.setForeground(white);
        messageInput.setCaretColor(white);
        messageInput.setFont(new Font("Arial", Font.PLAIN, 14));
        messageInput.setBorder(new EmptyBorder(14, 15, 14, 15));

        JButton send = new JButton("Send");
        send.setBackground(blue);
        send.setForeground(white);
        send.setFocusPainted(false);
        send.setBorderPainted(false);
        send.setFont(new Font("Arial", Font.BOLD, 13));

        bottom.add(messageInput, BorderLayout.CENTER);
        bottom.add(send, BorderLayout.EAST);

        chatPanel.add(bottom, BorderLayout.SOUTH);

        add(chatPanel, BorderLayout.CENTER);

        // SEND MESSAGE
        send.addActionListener(e -> sendMessage());
        messageInput.addActionListener(e -> sendMessage());

        // SAMPLE MESSAGES
        addMessage("Atif Khan", "Hey everyone!");
        addMessage("Zaheer Khan", "Welcome to SquirrelChat.");
        addMessage("Muhammad Asim", "Let's start building this project.");

        setVisible(true);
    }

    JLabel sectionLabel(String text) {

        JLabel label = new JLabel(text);
        label.setForeground(muted);
        label.setFont(new Font("Arial", Font.BOLD, 11));

        return label;
    }

    void addRoom(JPanel panel, String room) {

        JButton button = new JButton("#  " + room);

        button.setForeground(muted);
        button.setBackground(sidebar);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setMaximumSize(new Dimension(210, 38));

        button.addActionListener(e -> {
            roomTitle.setText(
                room.startsWith("#") ? room : "# " + room
            );
            messages.removeAll();
            messages.revalidate();
            messages.repaint();

            addMessage("System", "Welcome to " + room);
        });

        panel.add(button);
    }

    void addMessage(String sender, String message) {

        JPanel messagePanel = new JPanel();
        messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
        messagePanel.setBackground(bg);
        messagePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        messagePanel.setBorder(new EmptyBorder(8, 0, 8, 0));

        JLabel name = new JLabel(sender);
        name.setForeground(blue);
        name.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel content = new JLabel(message);
        content.setForeground(white);
        content.setFont(new Font("Arial", Font.PLAIN, 14));

        messagePanel.add(name);
        messagePanel.add(Box.createVerticalStrut(5));
        messagePanel.add(content);

        messages.add(messagePanel);
        messages.revalidate();
        messages.repaint();
    }

    void sendMessage() {

        String message = messageInput.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        addMessage("Muhammad Asim", message);

        messageInput.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChatFrame::new);
    }
}
