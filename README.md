# Online Reservation System

A Java-based Online Reservation System developed as part of the Oasis Infobyte AICTE Java Development Internship.

## Project Overview

The Online Reservation System allows users to log in, book train tickets, view reservation details, and cancel tickets using a unique PNR number.

The application uses Java Swing for its graphical user interface and MySQL for database management.

## Features

- Secure login with BCrypt password hashing.
- User-friendly dashboard.
- Train ticket booking.
- Automatic train name retrieval using train number.
- Passenger and journey detail validation.
- Unique PNR generation for every reservation.
- View reservation details using PNR.
- Cancel tickets with confirmation.
- Download ticket confirmation as a PDF.

## Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- Maven
- IntelliJ IDEA
- BCrypt
- OpenPDF

## Project Structure

```text
OnlineReservationSystem
│
├── src/main/java/com/reservation
│   ├── Main.java
│   ├── database
│   ├── dao
│   ├── model
│   └── ui
│
├── pom.xml
└── README.md
