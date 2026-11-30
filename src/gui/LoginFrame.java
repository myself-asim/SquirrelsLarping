package gui;
import javax.swing.*;

import java.awt.*;

public class LoginFrame extends JFrame{
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {
        setTitle("Squirrel's Larping - Login");
        setSize(1920, 1080);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(20, 20, 10, 10));
        panel.setBorder(
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );
        panel.setBackground(Color.CYAN);

        JLabel title = new JLabel(
            "Squirrel's Larping Login", SwingConstants.CENTER
        );

        usernameField = new JTextField();
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("LOGIN");
        JButton regButton = new JButton("REGISTER");

        usernameField.setPreferredSize(new Dimension(250, 35));
        passwordField.setPreferredSize(new Dimension(250, 35));

        panel.add(title);
        panel.add(new JLabel("USERNAME : "));
        panel.add(usernameField);
        panel.add(new JLabel("Password : "));
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(regButton);

        add(panel);

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Please Fill ALL Fields");
                    return;
            }
            JOptionPane.showMessageDialog(this, "Login Button Clicked!");
        });
        setVisible(true); 
    }
    public static void main(String[] args) {
        new LoginFrame();
    }
}