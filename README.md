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
## Database Setup

1. Install MySQL Server.
2. Create a database named `online_reservation`.
3. Create the required tables: `users`, `trains`, and `reservations`.
4. Insert sample train details into the `trains` table.
5. Configure the following environment variables in IntelliJ IDEA Run Configuration:

   - `DB_URL` – `jdbc:mysql://localhost:3306/online_reservation`
   - `DB_USER` – Your MySQL username.
   - `DB_PASSWORD` – Your MySQL password.

**Note:** Do not upload database passwords or other sensitive credentials to GitHub.

## How to Run

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Configure the MySQL database.
4. Set the required database environment variables.
5. Allow Maven to download the dependencies.
6. Run Main.java.
7. Log in using your configured user account.

## Application Screenshots

### Login Page
![Login](screenshots/Screenshot 2026-12-24 223537.png)

### Dashboard
![Dashboard](screenshots/Screenshot 2026-12-24 223625.png)

### Book Ticket
![Book Ticket](screenshots/Screenshot 2026-12-24 223740.png)

### View Reservation
![View Reservation](screenshots/Screenshot 2026-12-24 223753.png)

### Cancel Ticket
![Cancel Ticket](screenshots/Screenshot 2026-12-24 223827.png)

### Ticket Confirmation
![Ticket Confirmation](screenshots/Screenshot 2026-12-24 223937.png)
