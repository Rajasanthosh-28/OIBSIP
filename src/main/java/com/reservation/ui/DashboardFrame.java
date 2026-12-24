package com.reservation.ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Online Reservation System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("TRAIN RESERVATION SYSTEM");
        title.setBounds(110, 35, 400, 40);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(25, 55, 100));

        JLabel subtitle = new JLabel("Welcome! Manage Your Train Bookings", SwingConstants.CENTER);
        subtitle.setBounds(0, 80, 600, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton bookButton = createButton("Book Ticket", 130);
        JButton viewButton = createButton("View Reservation", 200);
        JButton cancelButton = createButton("Cancel Ticket", 270);
        JButton logoutButton = createButton("Logout", 350);

        bookButton.addActionListener(e -> new BookTicketFrame());
        viewButton.addActionListener(e -> new ViewReservationFrame());
        cancelButton.addActionListener(e -> new CancelTicketFrame());

        logoutButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame();
            }
        });

        panel.add(title);
        panel.add(subtitle);
        panel.add(bookButton);
        panel.add(viewButton);
        panel.add(cancelButton);
        panel.add(logoutButton);

        add(panel);
        setVisible(true);
    }

    private JButton createButton(String text, int y) {

        JButton button = new JButton(text);
        button.setBounds(180, y, 240, 45);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setBackground(new Color(35, 85, 150));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);

        return button;
    }
}