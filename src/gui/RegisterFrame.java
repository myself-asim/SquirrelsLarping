package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RegisterFrame extends JFrame {

    Color bg = new Color(49, 51, 56);
    Color card = new Color(43, 45, 49);
    Color input = new Color(30, 31, 34);
    Color blue = new Color(88, 101, 242);
    Color white = new Color(245, 246, 247);
    Color muted = new Color(181, 186, 193);

    public RegisterFrame() {

        setTitle("Squirrel's Larping - Register");
        setSize(900, 700);
        setMinimumSize(new Dimension(650, 600));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new GridBagLayout());
        main.setBackground(bg);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(card);
        panel.setBorder(new EmptyBorder(35, 45, 35, 45));
        panel.setPreferredSize(new Dimension(410, 570));

        JLabel logo = new JLabel("SquirrelChat");
        logo.setFont(new Font("Arial", Font.BOLD, 27));
        logo.setForeground(white);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Create your account");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(muted);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField username = field();
        JTextField email = field();

        JPasswordField password = passwordField();
        JPasswordField confirmPassword = passwordField();

        panel.add(logo);
        panel.add(Box.createVerticalStrut(8));
        panel.add(subtitle);
        panel.add(Box.createVerticalStrut(25));

        panel.add(group("USERNAME", username));
        panel.add(Box.createVerticalStrut(15));

        panel.add(group("EMAIL", email));
        panel.add(Box.createVerticalStrut(15));

        panel.add(group("PASSWORD", password));
        panel.add(Box.createVerticalStrut(15));

        panel.add(group("CONFIRM PASSWORD", confirmPassword));
        panel.add(Box.createVerticalStrut(25));

        JButton register = new JButton("Create Account");
        register.setBackground(blue);
        register.setForeground(white);
        register.setFont(new Font("Arial", Font.BOLD, 14));
        register.setFocusPainted(false);
        register.setBorderPainted(false);
        register.setMaximumSize(new Dimension(320, 44));
        register.setPreferredSize(new Dimension(320, 44));
        register.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(register);
        panel.add(Box.createVerticalStrut(20));

        JLabel text = new JLabel("Already have an account?");
        text.setForeground(muted);

        JButton login = new JButton("Log In");
        login.setForeground(new Color(0, 180, 255));
        login.setContentAreaFilled(false);
        login.setBorderPainted(false);
        login.setFocusPainted(false);

        JPanel loginPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 3, 0)
        );
        loginPanel.setBackground(card);
        loginPanel.add(text);
        loginPanel.add(login);

        panel.add(loginPanel);

        main.add(panel);
        add(main);

        register.addActionListener(e -> {

            String user = username.getText();
            String mail = email.getText();
            String pass = new String(password.getPassword());
            String confirm = new String(confirmPassword.getPassword());

            if (user.isBlank() || mail.isBlank()
                    || pass.isEmpty() || confirm.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill all fields."
                );

            } else if (!pass.equals(confirm)) {

                JOptionPane.showMessageDialog(
                    this, "Passwords do not match."
                );

            } else {

                JOptionPane.showMessageDialog(
                    this, "Registration clicked!"
                );
            }
        });

        login.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }

    JPanel group(String title, JComponent field) {

        JPanel group = new JPanel(new BorderLayout(0, 8));
        group.setBackground(card);
        group.setMaximumSize(new Dimension(320, 70));
        group.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel label = new JLabel(title);
        label.setForeground(muted);
        label.setFont(new Font("Arial", Font.BOLD, 11));

        group.add(label, BorderLayout.NORTH);
        group.add(field, BorderLayout.CENTER);

        return group;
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

    JPasswordField passwordField() {

        JPasswordField f = new JPasswordField();
        f.setFont(new Font("Arial", Font.PLAIN, 14));
        f.setBackground(input);
        f.setForeground(white);
        f.setCaretColor(white);
        f.setBorder(new EmptyBorder(12, 12, 12, 12));

        return f;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RegisterFrame::new);
    }
}
