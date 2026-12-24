package com.reservation.ui;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.FileOutputStream;

public class TicketConfirmationFrame extends JFrame {

    private final Color primaryColor = new Color(35, 85, 150);

    private final String pnr;
    private final String passenger;
    private final int trainNumber;
    private final String trainName;
    private final String classType;
    private final String date;
    private final String source;
    private final String destination;

    public TicketConfirmationFrame(
            String pnr,
            String passenger,
            int trainNumber,
            String trainName,
            String classType,
            String date,
            String source,
            String destination) {

        this.pnr = pnr;
        this.passenger = passenger;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.classType = classType;
        this.date = date;
        this.source = source;
        this.destination = destination;

        setTitle("Booking Confirmation - Online Reservation System");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

        // Main heading

        JLabel title = new JLabel(
                "BOOKING CONFIRMED",
                SwingConstants.CENTER
        );

        title.setBounds(30, 25, 540, 40);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(25, 130, 75));

        JLabel subtitle = new JLabel(
                "Your train ticket has been booked successfully!",
                SwingConstants.CENTER
        );

        subtitle.setBounds(20, 70, 560, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        // Ticket panel

        JPanel ticketPanel = new JPanel(null);

        ticketPanel.setBounds(55, 115, 490, 400);
        ticketPanel.setBackground(new Color(245, 248, 252));

        ticketPanel.setBorder(
                BorderFactory.createLineBorder(primaryColor, 2)
        );

        JLabel ticketTitle = new JLabel(
                "TRAIN RESERVATION TICKET",
                SwingConstants.CENTER
        );

        ticketTitle.setBounds(10, 15, 470, 30);
        ticketTitle.setFont(new Font("Arial", Font.BOLD, 20));
        ticketTitle.setForeground(primaryColor);

        JLabel pnrLabel = new JLabel("PNR NUMBER: " + pnr);

        pnrLabel.setBounds(25, 60, 440, 30);
        pnrLabel.setFont(new Font("Arial", Font.BOLD, 17));
        pnrLabel.setForeground(new Color(25, 130, 75));

        JLabel statusLabel = new JLabel("STATUS: CONFIRMED");

        statusLabel.setBounds(25, 100, 440, 25);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setForeground(new Color(25, 130, 75));

        addDetail(ticketPanel, "Passenger Name:", passenger, 145);
        addDetail(ticketPanel, "Train Number:",
                String.valueOf(trainNumber), 185);
        addDetail(ticketPanel, "Train Name:", trainName, 225);
        addDetail(ticketPanel, "Travel Class:", classType, 265);
        addDetail(ticketPanel, "Journey Date:", date, 305);
        addDetail(ticketPanel, "Source:", source, 345);
        addDetail(ticketPanel, "Destination:", destination, 375);

        ticketPanel.add(ticketTitle);
        ticketPanel.add(pnrLabel);
        ticketPanel.add(statusLabel);

        // Download button

        JButton downloadButton = new JButton("DOWNLOAD TICKET");

        downloadButton.setBounds(115, 545, 200, 45);
        downloadButton.setFont(new Font("Arial", Font.BOLD, 14));
        downloadButton.setBackground(primaryColor);
        downloadButton.setForeground(Color.WHITE);
        downloadButton.setFocusPainted(false);

        // Close button

        JButton closeButton = new JButton("CLOSE");

        closeButton.setBounds(335, 545, 140, 45);
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setFocusPainted(false);

        downloadButton.addActionListener(e -> downloadTicket());

        closeButton.addActionListener(e -> dispose());

        panel.add(title);
        panel.add(subtitle);
        panel.add(ticketPanel);
        panel.add(downloadButton);
        panel.add(closeButton);

        add(panel);

        setVisible(true);
    }

    // Display ticket details

    private void addDetail(
            JPanel panel,
            String label,
            String value,
            int y) {

        JLabel detail = new JLabel(label + "  " + value);

        detail.setBounds(25, y, 440, 30);
        detail.setFont(new Font("Arial", Font.PLAIN, 14));

        panel.add(detail);
    }

    // Download PDF ticket

    private void downloadTicket() {

        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setDialogTitle("Save Train Ticket");

        fileChooser.setSelectedFile(
                new File("Train_Ticket.pdf")
        );

        int result = fileChooser.showSaveDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        String path = fileChooser.getSelectedFile().getAbsolutePath();

        if (!path.toLowerCase().endsWith(".pdf")) {
            path += ".pdf";
        }

        File pdfFile = new File(path);

        if (pdfFile.exists()) {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "File already exists. Replace it?",
                    "Confirm Overwrite",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice != JOptionPane.YES_OPTION) {
                return;
            }
        }

        Document document = new Document(
                PageSize.A4, 45, 45, 45, 45
        );

        try (FileOutputStream outputStream =
                     new FileOutputStream(pdfFile)) {

            PdfWriter.getInstance(document, outputStream);

            document.open();

            // PDF colors

            Color navy = new Color(25, 55, 100);
            Color blue = new Color(35, 85, 150);
            Color lightBlue = new Color(235, 242, 250);
            Color green = new Color(25, 130, 75);
            Color lightGray = new Color(245, 247, 250);
            Color borderColor = new Color(225, 230, 238);

            // PDF fonts
            // Use OpenPDF Font constants, not java.awt.Font constants.

            com.lowagie.text.Font headerFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            22,
                            com.lowagie.text.Font.BOLD,
                            Color.WHITE
                    );

            com.lowagie.text.Font subFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA,
                            10,
                            com.lowagie.text.Font.NORMAL,
                            Color.WHITE
                    );

            com.lowagie.text.Font sectionFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            13,
                            com.lowagie.text.Font.BOLD,
                            navy
                    );

            com.lowagie.text.Font labelFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA,
                            10,
                            com.lowagie.text.Font.NORMAL,
                            Color.GRAY
                    );

            com.lowagie.text.Font valueFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            12,
                            com.lowagie.text.Font.BOLD,
                            navy
                    );

            com.lowagie.text.Font pnrFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            19,
                            com.lowagie.text.Font.BOLD,
                            green
                    );

            com.lowagie.text.Font routeFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA_BOLD,
                            16,
                            com.lowagie.text.Font.BOLD,
                            blue
                    );

            com.lowagie.text.Font footerFont =
                    FontFactory.getFont(
                            FontFactory.HELVETICA,
                            9,
                            com.lowagie.text.Font.NORMAL,
                            Color.GRAY
                    );

            // HEADER

            PdfPTable header = new PdfPTable(1);
            header.setWidthPercentage(100);

            PdfPCell headerCell = new PdfPCell();

            headerCell.setBackgroundColor(navy);
            headerCell.setBorder(Rectangle.NO_BORDER);
            headerCell.setPadding(22);

            Paragraph heading = new Paragraph(
                    "TRAIN RESERVATION SYSTEM",
                    headerFont
            );

            heading.setAlignment(Element.ALIGN_CENTER);

            Paragraph subHeading = new Paragraph(
                    "BOOKING CONFIRMATION",
                    subFont
            );

            subHeading.setAlignment(Element.ALIGN_CENTER);
            subHeading.setSpacingBefore(8);

            headerCell.addElement(heading);
            headerCell.addElement(subHeading);

            header.addCell(headerCell);

            document.add(header);

            document.add(new Paragraph(" "));

            // BOOKING STATUS

            PdfPTable statusTable = new PdfPTable(1);
            statusTable.setWidthPercentage(100);

            PdfPCell statusCell = new PdfPCell(
                    new Paragraph(
                            "BOOKING CONFIRMED",
                            FontFactory.getFont(
                                    FontFactory.HELVETICA_BOLD,
                                    12,
                                    com.lowagie.text.Font.BOLD,
                                    green
                            )
                    )
            );

            statusCell.setBackgroundColor(
                    new Color(230, 247, 237)
            );

            statusCell.setBorder(Rectangle.NO_BORDER);
            statusCell.setPadding(12);

            statusTable.addCell(statusCell);

            document.add(statusTable);

            document.add(new Paragraph(" "));

            // PNR NUMBER

            PdfPTable pnrTable = new PdfPTable(1);
            pnrTable.setWidthPercentage(100);

            PdfPCell pnrCell = new PdfPCell(
                    new Paragraph("                     PNR NUMBER: " + pnr, pnrFont)
            );

            pnrCell.setBackgroundColor(lightBlue);
            pnrCell.setBorderColor(blue);
            pnrCell.setBorderWidth(1.5f);
            pnrCell.setPadding(16);

            pnrTable.addCell(pnrCell);

            document.add(pnrTable);

            document.add(new Paragraph(" "));

            // JOURNEY ROUTE

            PdfPTable routeTable = new PdfPTable(3);

            routeTable.setWidthPercentage(100);
            routeTable.setWidths(new float[]{4, 2, 4});

            PdfPCell sourceCell = new PdfPCell(
                    new Paragraph(source.toUpperCase(), routeFont)
            );

            PdfPCell arrowCell = new PdfPCell(
                    new Paragraph("TO", routeFont)
            );

            PdfPCell destinationCell = new PdfPCell(
                    new Paragraph(destination.toUpperCase(), routeFont)
            );

            sourceCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            arrowCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            destinationCell.setHorizontalAlignment(Element.ALIGN_CENTER);

            sourceCell.setPadding(15);
            arrowCell.setPadding(15);
            destinationCell.setPadding(15);

            sourceCell.setBackgroundColor(lightBlue);
            arrowCell.setBackgroundColor(Color.WHITE);
            destinationCell.setBackgroundColor(lightBlue);

            sourceCell.setBorder(Rectangle.NO_BORDER);
            arrowCell.setBorder(Rectangle.NO_BORDER);
            destinationCell.setBorder(Rectangle.NO_BORDER);

            routeTable.addCell(sourceCell);
            routeTable.addCell(arrowCell);
            routeTable.addCell(destinationCell);

            document.add(routeTable);

            document.add(new Paragraph(" "));
            document.add(new Paragraph(
                    "PASSENGER & JOURNEY DETAILS",
                    sectionFont
            ));

            document.add(new Paragraph(" "));

            // PASSENGER DETAILS TABLE

            PdfPTable detailsTable = new PdfPTable(2);

            detailsTable.setWidthPercentage(100);
            detailsTable.setWidths(new float[]{3, 5});

            addPdfRow(detailsTable, "Passenger Name",
                    passenger, labelFont, valueFont, lightGray, borderColor);

            addPdfRow(detailsTable, "Train Number",
                    String.valueOf(trainNumber),
                    labelFont, valueFont, Color.WHITE, borderColor);

            addPdfRow(detailsTable, "Train Name",
                    trainName, labelFont, valueFont, lightGray, borderColor);

            addPdfRow(detailsTable, "Travel Class",
                    classType, labelFont, valueFont, Color.WHITE, borderColor);

            addPdfRow(detailsTable, "Journey Date",
                    date, labelFont, valueFont, lightGray, borderColor);

            addPdfRow(detailsTable, "Booking Status",
                    "CONFIRMED", labelFont, valueFont, Color.WHITE, borderColor);

            document.add(detailsTable);

            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));

            // FOOTER

            Paragraph footer = new Paragraph(
                    "Thank you for choosing our Train Reservation System!\n" +
                            "Please keep your PNR number for future reference.",
                    footerFont
            );

            footer.setAlignment(Element.ALIGN_CENTER);

            document.add(footer);

            document.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Ticket downloaded successfully!\n\nSaved at:\n" + path,
                    "Download Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {

            if (document.isOpen()) {
                document.close();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "PDF generation failed: " + e.getMessage(),
                    "Download Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    // PDF table row helper

    private void addPdfRow(
            PdfPTable table,
            String label,
            String value,
            com.lowagie.text.Font labelFont,
            com.lowagie.text.Font valueFont,
            Color background,
            Color borderColor) {

        PdfPCell labelCell = new PdfPCell(
                new Paragraph(label, labelFont)
        );

        PdfPCell valueCell = new PdfPCell(
                new Paragraph(value, valueFont)
        );

        labelCell.setBackgroundColor(background);
        valueCell.setBackgroundColor(background);

        labelCell.setPadding(12);
        valueCell.setPadding(12);

        labelCell.setBorderColor(borderColor);
        valueCell.setBorderColor(borderColor);

        table.addCell(labelCell);
        table.addCell(valueCell);
    }
}