package gui;
import gui.components.*;
import javax.swing.*;

import database.DBConnection;

import java.awt.*;

public class RegisterFrame extends JFrame {
    
    public RegisterFrame() {

        setTitle("Larping Squirrels");
        setSize(900, 750);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Background
        JPanel backgroundPanel = new JPanel(null);
        backgroundPanel.setBackground(MyThemes.LOGIN_PAGE_BACKGROUND);

        // Registration Card
        JPanel registerPanel = new JPanel(null);
        registerPanel.setBackground(MyThemes.LOGIN_CARD_BACKGROUND);
        registerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(65, 68, 75), 2),
            BorderFactory.createEmptyBorder(25, 35, 25, 35)
        ));

        // Center Card Manually
        registerPanel.setBounds(240, 30, 420, 650);

        // Header
        JLabel heading = new JLabel("Larping Squirrels", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        heading.setForeground(Color.WHITE);
        heading.setBounds(50, 30, 320, 30);

        JLabel subtitle = new JLabel(
            "Create your account to get started!",
            SwingConstants.CENTER
        );
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitle.setForeground(Color.WHITE);
        subtitle.setBounds(50, 65, 320, 25);

        registerPanel.add(heading);
        registerPanel.add(subtitle);

        // Username
        JLabel username = createLabel("USERNAME*");
        username.setBounds(50, 115, 320, 20);

        JTextField userField = createTextField();
        userField.setBounds(50, 140, 320, 44);

        // Email
        JLabel email = createLabel("EMAIL*");
        email.setBounds(50, 200, 320, 20);

        JTextField emailField = createTextField();
        emailField.setBounds(50, 225, 320, 44);

        // Password
        JLabel password = createLabel("PASSWORD*");
        password.setBounds(50, 285, 320, 20);

        JPasswordField passwordField = createPasswordField();
        passwordField.setBounds(50, 310, 320, 44);

        // Confirm Password
        JLabel confirmPassword = createLabel("CONFIRM PASSWORD*");
        confirmPassword.setBounds(50, 370, 320, 20);

        JPasswordField confirmPasswordField = createPasswordField();
        confirmPasswordField.setBounds(50, 395, 320, 44);

        // Register Button
        JButton registerButton = new JButton("Create Account");
        registerButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        registerButton.setBackground(MyThemes.PRIMARY_BUTTON);
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBounds(50, 465, 320, 44);

        // Login Navigation
        JLabel haveAccount = new JLabel("Already have an account?");
        haveAccount.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        haveAccount.setForeground(Color.LIGHT_GRAY);
        haveAccount.setBounds(55, 530, 175, 25);

        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        loginButton.setForeground(MyThemes.PRIMARY_BUTTON);
        loginButton.setBorderPainted(false);
        loginButton.setContentAreaFilled(false);
        loginButton.setFocusPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setBounds(225, 530, 70, 25);

        // Add Components to Card
        registerPanel.add(username);
        registerPanel.add(userField);

        registerPanel.add(email);
        registerPanel.add(emailField);

        registerPanel.add(password);
        registerPanel.add(passwordField);

        registerPanel.add(confirmPassword);
        registerPanel.add(confirmPasswordField);

        registerPanel.add(registerButton);
        registerPanel.add(haveAccount);
        registerPanel.add(loginButton);

        // Add Card to Background
        backgroundPanel.add(registerPanel);

        setContentPane(backgroundPanel);

        // Navigation
        loginButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        registerButton.addActionListener(e -> {
            String entered_username = userField.getText().trim();
            String entered_email = emailField.getText().trim();
            String entered_password = new String(passwordField.getPassword());
            String entered_confirm = new String(confirmPasswordField.getPassword());

            if (entered_username.isEmpty() || entered_email.isEmpty()
                    || entered_password.isEmpty() || entered_confirm.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                return;
            }

            if (!entered_password.equals(entered_confirm)) {
                JOptionPane.showMessageDialog(this, "Password and Confirm Password should be the same.");
                return;
            }

            DBConnection db = new DBConnection();
            boolean success = db.registerUser(entered_username, entered_email, entered_password);

            if (success) {
                JOptionPane.showMessageDialog(this, "Registration Successful!");
                new LoginFrame();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Registration Failed! (Username or email may already exist)");
            }
        });

        setVisible(true);
    }

    // Label Factory
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setForeground(MyThemes.MAIN_TEXT);

        return label;
    }

    // TextField Factory
    private JTextField createTextField() {

        JTextField field = new JTextField();

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(MyThemes.MAIN_TEXT);
        field.setBackground(MyThemes.INPUT_FIELD_BACKGROUND);
        field.setCaretColor(Color.WHITE);

        return field;
    }

    // PasswordField Factory
    private JPasswordField createPasswordField() {

        JPasswordField field = new JPasswordField();

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(MyThemes.MAIN_TEXT);
        field.setBackground(MyThemes.INPUT_FIELD_BACKGROUND);
        field.setCaretColor(Color.WHITE);

        return field;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RegisterFrame::new);
    }
}
