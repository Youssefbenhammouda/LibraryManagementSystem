package org.libmansys.ui;

import java.util.Arrays;

import javax.swing.*;

public class LoginMenu extends JFrame {

    private final Authenticator authenticator;
    private final Runnable onSuccess;

    public LoginMenu(Authenticator authenticator, Runnable onSuccess) {
        this.authenticator = authenticator;
        this.onSuccess = onSuccess;
    }

    public void runLibraryProgram() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        JLabel label = new JLabel("Enter Password:");
        JPasswordField passwordField = new JPasswordField(20);
        JButton loginButton = new JButton("Login");

        loginButton.addActionListener(e -> {
            char[] password = passwordField.getPassword();
            boolean ok = authenticator.authenticate(password);
            Arrays.fill(password, '\0');

            if (ok) {
                JOptionPane.showMessageDialog(null, "Login successful!");
                dispose();
                onSuccess.run();
            } else {
                JOptionPane.showMessageDialog(null, "Login failed. Please try again.");
                passwordField.setText("");
            }
        });

        panel.add(label);
        panel.add(passwordField);
        panel.add(loginButton);

        add(panel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}