package com.mobinyousefi.pharmacy.ui;

import javax.swing.*;
import java.awt.*;

/**
 * Project: Pharmacy Management System
 * File: LoginFrame.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Simple admin login window; in a real system, credentials should be verified from DB.
 */
public class LoginFrame extends JFrame {

    private final JTextField usernameField;
    private final JPasswordField passwordField;

    public LoginFrame() {
        super("Pharmacy Management - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 220);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel titleLabel = new JLabel("Pharmacy Management System", SwingConstants.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 18f));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        formPanel.add(new JLabel("Username:"));
        usernameField = new JTextField("admin");
        formPanel.add(usernameField);
        formPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField("admin");
        formPanel.add(passwordField);
        mainPanel.add(formPanel, BorderLayout.CENTER);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(e -> handleLogin());
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(loginButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        // For demo purposes, accept a fixed admin/admin credential.
        if ("admin".equals(username) && "admin".equals(password)) {
            SwingUtilities.invokeLater(() -> {
                dispose();
                new MainFrame().setVisible(true);
            });
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid credentials. Try admin / admin.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
