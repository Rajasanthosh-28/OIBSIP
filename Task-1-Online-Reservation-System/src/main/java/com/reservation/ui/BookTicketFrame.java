package com.reservation.ui;

import com.reservation.dao.ReservationDAO;
import com.reservation.dao.TrainDAO;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class BookTicketFrame extends JFrame {

    private JTextField passengerField;
    private JTextField trainNumberField;
    private JTextField trainNameField;
    private JTextField dateField;
    private JTextField sourceField;
    private JTextField destinationField;

    private JComboBox<String> classBox;

    private final Color primaryColor = new Color(35, 85, 150);
    private final Color backgroundColor = new Color(245, 248, 252);

    public BookTicketFrame() {

        setTitle("Online Reservation System - Book Ticket");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBackground(backgroundColor);

        JLabel title = new JLabel(
                "TRAIN TICKET BOOKING", SwingConstants.CENTER);
        title.setBounds(50, 25, 500, 40);
        title.setFont(new Font("Arial", Font.BOLD, 23));
        title.setForeground(primaryColor);

        JLabel subtitle = new JLabel(
                "Enter passenger and journey details",
                SwingConstants.CENTER);
        subtitle.setBounds(50, 65, 500, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(title);
        panel.add(subtitle);

        addLabel(panel, "Passenger Name:", 80, 120);
        passengerField = addTextField(panel, 260, 120);

        addLabel(panel, "Train Number:", 80, 175);
        trainNumberField = addTextField(panel, 260, 175);

        addLabel(panel, "Train Name:", 80, 230);
        trainNameField = addTextField(panel, 260, 230);
        trainNameField.setEditable(false);
        trainNameField.setBackground(new Color(230, 235, 242));

        addLabel(panel, "Travel Class:", 80, 285);

        classBox = new JComboBox<>(
                new String[]{
                        "Sleeper",
                        "AC 3 Tier",
                        "AC 2 Tier",
                        "AC First Class"
                }
        );

        classBox.setBounds(260, 285, 250, 35);
        classBox.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(classBox);

        addLabel(panel, "Journey Date:", 80, 340);
        dateField = addTextField(panel, 260, 340);

        addLabel(panel, "Source Station:", 80, 395);
        sourceField = addTextField(panel, 260, 395);

        addLabel(panel, "Destination:", 80, 450);
        destinationField = addTextField(panel, 260, 450);

        JButton bookButton = new JButton("BOOK TICKET");

        bookButton.setBounds(190, 520, 220, 45);
        bookButton.setFont(new Font("Arial", Font.BOLD, 16));
        bookButton.setBackground(primaryColor);
        bookButton.setForeground(Color.WHITE);
        bookButton.setFocusPainted(false);

        panel.add(bookButton);

        trainNumberField.addActionListener(e -> fetchTrainDetails());

        bookButton.addActionListener(e -> bookTicket());

        add(panel);
        setVisible(true);
    }

    private void addLabel(JPanel panel, String text, int x, int y) {

        JLabel label = new JLabel(text);

        label.setBounds(x, y, 170, 35);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(new Color(45, 55, 70));

        panel.add(label);
    }

    private JTextField addTextField(JPanel panel, int x, int y) {

        JTextField field = new JTextField();

        field.setBounds(x, y, 250, 35);
        field.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(field);

        return field;
    }

    private void fetchTrainDetails() {

        String number = trainNumberField.getText().trim();

        try {

            int trainNumber = Integer.parseInt(number);

            TrainDAO trainDAO = new TrainDAO();

            String trainName = trainDAO.getTrainName(trainNumber);

            if (trainName != null) {

                trainNameField.setText(trainName);

                JOptionPane.showMessageDialog(this, "Train Found!");

            } else {

                trainNameField.setText("");

                JOptionPane.showMessageDialog(this, "Train Not Found!");
            }

        } catch (NumberFormatException e) {

            trainNameField.setText("");

            JOptionPane.showMessageDialog(this,
                    "Enter a valid train number!");
        }
    }

    private void bookTicket() {

        String passenger = passengerField.getText().trim();
        String trainNumber = trainNumberField.getText().trim();
        String trainName = trainNameField.getText().trim();
        String classType = (String) classBox.getSelectedItem();
        String date = dateField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();

        if (passenger.isEmpty() || trainNumber.isEmpty() ||
                trainName.isEmpty() || date.isEmpty() ||
                source.isEmpty() || destination.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
            return;
        }

        if (!passenger.matches("[a-zA-Z ]+") ||
                passenger.length() < 3) {

            JOptionPane.showMessageDialog(this,
                    "Enter a valid passenger name!");
            return;
        }

        if (!trainNumber.matches("\\d+")) {

            JOptionPane.showMessageDialog(this,
                    "Train number must contain only digits!");
            return;
        }

        if (source.equalsIgnoreCase(destination)) {

            JOptionPane.showMessageDialog(this,
                    "Source and destination cannot be the same!");
            return;
        }

        try {

            LocalDate journeyDate = LocalDate.parse(date);

            if (journeyDate.isBefore(LocalDate.now())) {

                JOptionPane.showMessageDialog(this,
                        "Journey date cannot be in the past!");
                return;
            }

            int number = Integer.parseInt(trainNumber);

            ReservationDAO dao = new ReservationDAO();

            String pnr = dao.bookTicket(
                    passenger,
                    number,
                    trainName,
                    classType,
                    date,
                    source,
                    destination
            );
            if (pnr != null) {

                new TicketConfirmationFrame(
                        pnr,
                        passenger,
                        number,
                        trainName,
                        classType,
                        date,
                        source,
                        destination
                );

                dispose();
            } else {

                JOptionPane.showMessageDialog(this,
                        "Booking Failed! Please try again.");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Invalid date! Use YYYY-MM-DD format.");
        }
    }
}