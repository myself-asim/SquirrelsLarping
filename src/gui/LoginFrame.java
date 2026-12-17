package gui;
import gui.components.*;
import database.DBConnection;
import javax.swing.*;
import java.awt.*;
import client.UserSession;

public class LoginFrame extends JFrame{
    public LoginFrame () {

        setTitle("Larping Squirrels");
        setSize(900, 650);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(new GridBagLayout());
        loginPanel.setBackground(MyThemes.LOGIN_PAGE_BACKGROUND);

        JPanel userGroup = new JPanel();
        userGroup.setLayout(new BoxLayout(userGroup, BoxLayout.Y_AXIS));
        userGroup.setBackground(MyThemes.LOGIN_PAGE_BACKGROUND);
        userGroup.setPreferredSize(new Dimension(320, 350));
        userGroup.setMaximumSize(new Dimension(320, 350));

        JLabel heading = new JLabel("Larping Squirrels");
        heading.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        heading.setForeground(Color.WHITE);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("We're so excited to see you again!");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        subtitle.setForeground(Color.WHITE);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.add(heading);
        header.add(Box.createVerticalStrut(10));
        header.add(subtitle);
        header.setBackground(MyThemes.LOGIN_PAGE_BACKGROUND);

        JLabel username = new JLabel("USERNAME*");
        username.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        username.setForeground(MyThemes.MAIN_TEXT);
        username.setAlignmentX(Component.LEFT_ALIGNMENT);
        username.setForeground(MyThemes.MAIN_TEXT);

        JTextField userField = new JTextField();
        userField.setPreferredSize(new Dimension(320, 44));
        userField.setMinimumSize(new Dimension(320, 44));
        userField.setMaximumSize(new Dimension(320, 44));
        userField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userField.setAlignmentX(Component.LEFT_ALIGNMENT);
        userField.setForeground(MyThemes.MAIN_TEXT);
        userField.setBackground(MyThemes.INPUT_FIELD_BACKGROUND);
        userField.setCaretColor(MyThemes.SECONDARY_TEXT);
        

        JLabel password = new JLabel("PASSWORD*");
        password.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        password.setAlignmentX(Component.LEFT_ALIGNMENT);
        password.setForeground(MyThemes.MAIN_TEXT);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setPreferredSize(new Dimension(320, 44));
        passwordField.setMaximumSize(new Dimension(320, 44));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.setBackground(MyThemes.INPUT_FIELD_BACKGROUND);
        passwordField.setForeground(MyThemes.MAIN_TEXT);

        JButton loginButton = new JButton("Login"); 
        loginButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        loginButton.setPreferredSize(new Dimension(320, 44));
        loginButton.setMaximumSize(new Dimension(320, 44)); 
        loginButton.setBackground(MyThemes.PRIMARY_BUTTON);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setMaximumSize(new Dimension(320, 55));
        buttonPanel.setPreferredSize(new Dimension(320, 55));
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonPanel.add(loginButton);
        buttonPanel.setBackground(MyThemes.LOGIN_PAGE_BACKGROUND);

        JPanel registerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));

        JLabel noAccount = new JLabel("Need an Accout? ");
        noAccount.setForeground(Color.LIGHT_GRAY);

        JButton registerButton = new JButton("Register");
        registerButton.setBorderPainted(false);
        registerButton.setContentAreaFilled(false);
        registerButton.setFocusPainted(false);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.setForeground(MyThemes.PRIMARY_BUTTON);
        registerButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        registerPanel.setPreferredSize(new Dimension(320, 35));
        registerPanel.setMaximumSize(new Dimension(320, 35));
        registerPanel.setMinimumSize(new Dimension(320, 35));
        registerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerPanel.setBackground(MyThemes.LOGIN_PAGE_BACKGROUND);

        registerPanel.add(noAccount);
        registerPanel.add(registerButton);
      
        add(loginPanel);
        
        userGroup.add(username);
        userGroup.add(Box.createVerticalStrut(7));
        userGroup.add(userField);
        userGroup.add(Box.createVerticalStrut(15));
        userGroup.add(password);
        userGroup.add(Box.createVerticalStrut(7));
        userGroup.add(passwordField);
        userGroup.add(Box.createVerticalStrut(7));
        userGroup.add(buttonPanel);
        userGroup.add(registerPanel);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 25, 0);

        loginPanel.add(header, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 0, 0);
        loginPanel.add(userGroup, gbc);

        loginButton.addActionListener(e -> {
            DBConnection db = new DBConnection();
            String entered_username = userField.getText().trim();
            String entered_password = new String(passwordField.getPassword());

            if (entered_username.isEmpty() || entered_password.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password!"
                );
                return;
            }
            boolean success = db.loginUser(entered_username, entered_password);
            if (success) {
                JOptionPane.showMessageDialog(
                    this,
                    "Login Successful!"
                );

                UserSession.setUser(entered_username);
                new ChatFrame(userField.getText()).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password!"
                );
            }
        });

        registerButton.addActionListener(e -> {
            new RegisterFrame();
            this.dispose();
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}