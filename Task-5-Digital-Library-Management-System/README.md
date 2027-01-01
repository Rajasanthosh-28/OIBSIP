# 📚 Digital Library Management System

### A Smart Web-Based Library Management Platform

A full-stack Digital Library Management System developed as part of the **Oasis Infobyte Java Development Internship (OIBSIP) – Task 5**.

The application provides a centralized platform for managing library operations, including book catalogues, user accounts, book borrowing, returns, reservations, and overdue fines. It features dedicated dashboards for administrators and library members.

---

## 🚀 Technology Stack

| Category | Technologies |
|---|---|
| Backend | Java 21, Spring Boot |
| Frameworks | Spring Data JPA, Spring Security |
| Database | MySQL |
| Frontend | HTML5, CSS3, JavaScript |
| Build Tool | Maven |
| IDE | IntelliJ IDEA |
| Version Control | Git, GitHub |

---

## ✨ Key Features

### 👨‍💼 Administrator Module

- Secure administrator authentication.
- Add, edit, and delete library books.
- Manage registered library members.
- View all issued books and their due dates.
- Monitor active book loans.
- Manage overdue fines and payment status.
- View and manage book reservations.
- Review and respond to user queries.
- Enable or disable member accounts.

### 👤 User Module

- New user registration and secure login.
- Browse the available book catalogue.
- Search books by title and author.
- View book availability.
- Borrow available books.
- Return previously issued books.
- View borrowing history.
- Reserve currently unavailable books.
- Check outstanding fines and payment information.

### 💰 Fine Management

- Automatic overdue fine calculation.
- Fine rate: ₹5 per overdue day.
- Fine records generated during book returns.
- Administrator can mark fines as paid.

### 📖 Book Management

- Maintain book information, including:
  - Book title
  - Author
  - ISBN
  - Category
  - Total quantity
  - Available quantity
- Automatically update available book quantities during issue and return operations.

---

## 🏗️ Project Architecture

The project follows a layered Spring Boot architecture.

```text
Digital Library Management System
│
├── backend/
│   └── library-backend/
│       └── src/main/
│           ├── java/com/oibsip/library/
│           │   ├── config/
│           │   ├── controller/
│           │   ├── dto/
│           │   ├── model/
│           │   ├── repository/
│           │   ├── service/
│           │   └── LibraryBackendApplication.java
│           │
│           └── resources/
│               ├── static/
│               │   ├── css/
│               │   ├── js/
│               │   ├── pages/
│               │   └── index.html
│               └── application.properties
│
├── frontend/
│   ├── css/
│   ├── js/
│   ├── pages/
│   └── index.html
│
├── database/
│
├── screenshots/
│   ├── 01-home.png
│   ├── 02-registration.png
│   ├── 03-user-dashboard.png
│   ├── 04-admin-dashboard.png
│   └── 05-library-management.png
│
└── README.md
```

---

## ⚙️ Installation and Setup

### Prerequisites

Ensure the following software is installed:

- Java JDK 21
- IntelliJ IDEA
- MySQL Server
- MySQL Workbench
- Maven

### 1. Clone the Repository

```bash
git clone https://github.com/Rajasanthosh-28/OIBSIP.git
```

Navigate to the project directory:

```bash
cd OIBSIP/Task-5-Digital-Library-Management-System
```

### 2. Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE library_db;
```

The application uses Spring Data JPA to create and update the required database tables automatically.

### 3. Configure Environment Variables

Configure the following environment variables in your IntelliJ IDEA Run Configuration:

| Variable | Description |
|---|---|
| DB_PASSWORD | MySQL root password |
| ADMIN_EMAIL | Administrator email |
| ADMIN_PASSWORD | Administrator login password |

The application reads these values from environment variables rather than storing passwords directly in the configuration file.

### 4. Open the Backend Project

1. Open IntelliJ IDEA.
2. Select **Open**.
3. Navigate to `backend/library-backend`.
4. Open the project.
5. Allow Maven to download the dependencies.

### 5. Run the Application

Locate and execute:

`LibraryBackendApplication.java`

Once the Spring Boot application starts successfully, open:

**Application URL:**

http://localhost:8080/

---

## 🖥️ Application Screenshots

### 1. Home Page

![Digital Library Home Page](screenshots/01-home.png)

### 2. User Registration

![User Registration](screenshots/02-registration.png)

### 3. User Dashboard

![User Dashboard](screenshots/03-user-dashboard.png)

### 4. Administrator Dashboard

![Administrator Dashboard](screenshots/04-admin-dashboard.png)

### 5. Library Management

![Library Management](screenshots/05-library-management.png)

---

## 🔐 Security

- Password encryption using BCrypt.
- Role-based access control for Admin and User accounts.
- Spring Security authentication.
- Session-based login management.
- Environment-based credential configuration.

---

## 🎯 Project Objectives

This project demonstrates practical implementation of:

- Java object-oriented programming.
- Spring Boot application development.
- RESTful API development.
- MySQL database integration.
- Spring Data JPA and Hibernate.
- Authentication and authorization.
- Frontend and backend integration.
- Git and GitHub version control.

---

## 👨‍💻 Developer

**Rajasanthosh G.**

Computer Science and Engineering Student

**GitHub:** [Rajasanthosh-28](https://github.com/Rajasanthosh-28)

**Repository:** [OIBSIP – Oasis Infobyte Internship Projects](https://github.com/Rajasanthosh-28/OIBSIP)

---

## 🏢 Internship Information

| Detail | Description |
|---|---|
| Organization | Oasis Infobyte |
| Internship | Java Development Internship |
| Internship Task | Task 5 |
| Project | Digital Library Management System |

---

⭐ **If you find this project interesting, consider giving the repository a star!**
