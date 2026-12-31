package com.reservation.ui;

import com.reservation.dao.ReservationDAO;
import com.reservation.model.Reservation;

import javax.swing.*;
import java.awt.*;

public class CancelTicketFrame extends JFrame {

    private JTextField pnrField;

    public CancelTicketFrame() {

        setTitle("Cancel Train Ticket");
        setSize(450, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("CANCEL RESERVATION");
        title.setBounds(100, 30, 280, 30);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel pnrLabel = new JLabel("Enter PNR:");
        pnrLabel.setBounds(50, 100, 100, 30);

        pnrField = new JTextField();
        pnrField.setBounds(150, 100, 200, 30);

        JButton cancelButton = new JButton("Cancel Ticket");
        cancelButton.setBounds(145, 155, 150, 35);

        cancelButton.addActionListener(e -> cancelTicket());

        panel.add(title);
        panel.add(pnrLabel);
        panel.add(pnrField);
        panel.add(cancelButton);

        add(panel);
        setVisible(true);
    }

    private void cancelTicket() {

        String pnr = pnrField.getText().trim();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter PNR!");
            return;
        }

        ReservationDAO dao = new ReservationDAO();

        Reservation reservation = dao.getReservationByPNR(pnr);

        if (reservation == null) {
            JOptionPane.showMessageDialog(this,
                    "Reservation not found!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Passenger: " + reservation.getPassengerName() +
                        "\nTrain: " + reservation.getTrainName() +
                        "\nJourney Date: " + reservation.getJourneyDate() +
                        "\n\nAre you sure you want to cancel?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            boolean cancelled = dao.cancelReservation(pnr);

            if (cancelled) {
                JOptionPane.showMessageDialog(this,
                        "Ticket Cancelled Successfully!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Cancellation Failed!");
            }
        }
    }
}