package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    Color bg = new Color(49, 51, 56);
    Color card = new Color(43, 45, 49);
    Color input = new Color(30, 31, 34);
    Color blue = new Color(88, 101, 242);
    Color white = new Color(245, 246, 247);
    Color muted = new Color(181, 186, 193);

    public LoginFrame() {

        setTitle("Squirrel's Larping - Login'");
        setSize(900, 650);
        setMinimumSize(new Dimension(650, 500));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new GridBagLayout());
        main.setBackground(bg);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(card);
        panel.setBorder(new EmptyBorder(40, 45, 40, 45));
        panel.setPreferredSize(new Dimension(410, 430));

        JLabel logo = new JLabel("Squirrel's Larping - Login");
        logo.setFont(new Font("Arial", Font.BOLD, 16));
        logo.setForeground(white);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Welcome back!");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(muted);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField username = field();

        JPasswordField password = new JPasswordField();
        stylePassword(password);

        JPanel userGroup = new JPanel(new BorderLayout(0, 8));
        userGroup.setBackground(card);
        userGroup.setMaximumSize(new Dimension(320, 75));
        userGroup.setAlignmentX(Component.CENTER_ALIGNMENT);
        userGroup.add(label("USERNAME"), BorderLayout.NORTH);
        userGroup.add(username, BorderLayout.CENTER);

        JPanel passGroup = new JPanel(new BorderLayout(0, 8));
        passGroup.setBackground(card);
        passGroup.setMaximumSize(new Dimension(320, 75));
        passGroup.setAlignmentX(Component.CENTER_ALIGNMENT);
        passGroup.add(label("PASSWORD"), BorderLayout.NORTH);
        passGroup.add(password, BorderLayout.CENTER);

        JButton login = new JButton("Log In");
        login.setBackground(blue);
        login.setForeground(white);
        login.setFont(new Font("Arial", Font.BOLD, 14));
        login.setFocusPainted(false);
        login.setBorderPainted(false);
        login.setMaximumSize(new Dimension(320, 44));
        login.setPreferredSize(new Dimension(320, 44));
        login.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton register = new JButton("Register");
        register.setForeground(new Color(0, 180, 255));
        register.setContentAreaFilled(false);
        register.setBorderPainted(false);
        register.setFocusPainted(false);

        JLabel text = new JLabel("Need an account?");
        text.setForeground(muted);

        JPanel registerPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 3, 0)
        );
        registerPanel.setBackground(card);
        registerPanel.add(text);
        registerPanel.add(register);

        panel.add(logo);
        panel.add(Box.createVerticalStrut(8));
        panel.add(subtitle);
        panel.add(Box.createVerticalStrut(35));
        panel.add(userGroup);
        panel.add(Box.createVerticalStrut(20));
        panel.add(passGroup);
        panel.add(Box.createVerticalStrut(25));
        panel.add(login);
        panel.add(Box.createVerticalStrut(20));
        panel.add(registerPanel);

        main.add(panel);
        add(main);

        login.addActionListener(e -> {
            String user = username.getText();
            String pass = new String(password.getPassword());

            if (user.isBlank() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Please fill all fields."
                );
            } else {
                JOptionPane.showMessageDialog(
                    this, "Login clicked!"
                );
            }
        });

        register.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this, "Registration coming soon!"
            )
        );

        setVisible(true);
    }

    JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(muted);
        l.setFont(new Font("Arial", Font.BOLD, 11));
        return l;
    }

    JTextField field() {
        JTextField f = new JTextField();
        f.setFont(new Font("Arial", Font.PLAIN, 14));
        f.setBackground(input);
        f.setForeground(white);
        f.setCaretColor(white);
        f.setBorder(new EmptyBorder(12, 12, 12, 12));
        return f;
    }

    void stylePassword(JPasswordField f) {
        f.setFont(new Font("Arial", Font.PLAIN, 14));
        f.setBackground(input);
        f.setForeground(white);
        f.setCaretColor(white);
        f.setBorder(new EmptyBorder(12, 12, 12, 12));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}
