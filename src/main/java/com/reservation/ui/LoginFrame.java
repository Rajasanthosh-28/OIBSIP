package com.reservation.ui;

import com.reservation.dao.UserDAO;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Online Reservation System - Login");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("TRAIN RESERVATION SYSTEM");
        title.setBounds(80, 40, 380, 35);
        title.setFont(new Font("Arial", Font.BOLD, 21));
        title.setForeground(new Color(25, 55, 100));

        JLabel subtitle = new JLabel("Welcome! Please Login");
        subtitle.setBounds(165, 85, 250, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(75, 145, 100, 30);

        usernameField = new JTextField();
        usernameField.setBounds(180, 145, 230, 35);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(75, 200, 100, 30);

        passwordField = new JPasswordField();
        passwordField.setBounds(180, 200, 230, 35);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(165, 275, 150, 40);
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setBackground(new Color(35, 85, 150));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);

        loginButton.addActionListener(e -> login());

        panel.add(title);
        panel.add(subtitle);
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginButton);

        add(panel);
        setVisible(true);
    }

    private void login() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter username and password!");
            return;
        }

        UserDAO userDAO = new UserDAO();

        if (userDAO.validateUser(username, password)) {

            JOptionPane.showMessageDialog(this, "Login Successful!");

            new DashboardFrame();
            dispose();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password!");
        }
    }
}