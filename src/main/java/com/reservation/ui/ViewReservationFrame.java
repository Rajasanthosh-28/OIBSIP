package com.reservation.ui;

import com.reservation.dao.ReservationDAO;
import com.reservation.model.Reservation;

import javax.swing.*;
import java.awt.*;

public class ViewReservationFrame extends JFrame {

    private JTextField pnrField;

    public ViewReservationFrame() {

        setTitle("View Reservation");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("SEARCH RESERVATION");
        title.setBounds(110, 30, 250, 30);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel pnrLabel = new JLabel("Enter PNR:");
        pnrLabel.setBounds(50, 100, 100, 30);

        pnrField = new JTextField();
        pnrField.setBounds(150, 100, 200, 30);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(150, 155, 120, 35);

        searchButton.addActionListener(e -> searchReservation());

        panel.add(title);
        panel.add(pnrLabel);
        panel.add(pnrField);
        panel.add(searchButton);

        add(panel);
        setVisible(true);
    }

    private void searchReservation() {

        String pnr = pnrField.getText().trim();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter PNR number!");
            return;
        }

        ReservationDAO dao = new ReservationDAO();

        Reservation reservation = dao.getReservationByPNR(pnr);

        if (reservation != null) {

            String details =
                    "PNR: " + reservation.getPnr() +
                            "\nPassenger: " + reservation.getPassengerName() +
                            "\nTrain: " + reservation.getTrainName() +
                            "\nTrain Number: " + reservation.getTrainNumber() +
                            "\nClass: " + reservation.getClassType() +
                            "\nJourney Date: " + reservation.getJourneyDate() +
                            "\nSource: " + reservation.getSource() +
                            "\nDestination: " + reservation.getDestination();

            JOptionPane.showMessageDialog(this, details);

        } else {
            JOptionPane.showMessageDialog(this, "Reservation Not Found!");
        }
    }
}