# 🏦 ATM Interface – OIBSIP Task 3

A Java-based ATM Interface application developed as part of the Oasis Infobyte (OIBSIP) Java Development Internship.

The project includes a console-based ATM application and an interactive web-based ATM banking system.

## 🚀 Project Overview

The ATM Interface allows users to securely log in using their User ID and PIN and perform basic banking operations such as deposits, withdrawals, money transfers and transaction history viewing.

## 🛠️ Technologies Used

### Console Application
- Java
- Object-Oriented Programming (OOP)

### Web Application
- HTML5
- CSS3
- JavaScript
- Bootstrap 5

### Backend
- Java
- Spring Boot
- Spring Data JPA
- REST API
- Maven

### Database
- MySQL
- Hibernate

## ✨ Features

- User login with PIN authentication
- Three login attempts
- Account balance checking
- Cash deposit
- Cash withdrawal
- Money transfer between accounts
- Transaction history
- Interactive banking dashboard
- MySQL database integration
- Responsive user interface

## 📂 Project Structure

```text
Task-3-ATM-Interface/
│
├── src/
│   ├── ATM.java
│   ├── Account.java
│   ├── Bank.java
│   ├── Main.java
│   └── Transaction.java
│
├── backend/
│   └── atm-backend/
│       ├── src/main/java/com/oibsip/atm/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── model/
│       │   ├── repository/
│       │   └── service/
│       │
│       └── src/main/resources/
│           └── application.properties
│
└── frontend/
    ├── index.html
    ├── dashboard.html
    ├── style.css
    ├── script.js
    └── dashboard.js
```

## 🔑 Demo Login Credentials

| User ID | PIN | Account Holder | Initial Balance |
|---|---|---|---|
| USER001 | 1234 | Raj | ₹10,000 |
| USER002 | 5678 | Arun | ₹15,000 |
| USER003 | 9012 | Kumar | ₹20,000 |

These are demonstration accounts initialized by the backend.

## ⚙️ Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/Rajasanthosh-28/OIBSIP.git
```

### 2. Open the Project

Navigate to:

```text
OIBSIP/Task-3-ATM-Interface
```

Open the project using IntelliJ IDEA.

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE atm_db;
```

### 4. Configure Database Credentials

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/atm_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

Set the `DB_PASSWORD` environment variable to your local MySQL password before starting the backend.

### 5. Run the Backend

Open the backend project in IntelliJ IDEA.

Run:

```text
AtmBackendApplication.java
```

The backend runs at:

```text
http://localhost:8080
```

### 6. Run the Frontend

Open:

```text
frontend/index.html
```

in your browser after starting the backend.

## 🔗 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/login` | User login |
| GET | `/api/accounts/{userId}` | Get account details |
| POST | `/api/accounts/{userId}/deposit` | Deposit money |
| POST | `/api/accounts/{userId}/withdraw` | Withdraw money |
| POST | `/api/accounts/{userId}/transfer` | Transfer money |
| GET | `/api/transactions/{userId}` | View transaction history |

## 🎯 Internship Details

- Organization: Oasis Infobyte
- Internship Domain: Java Development
- Task: Task 3 – ATM Interface
- Repository: OIBSIP

## 👨‍💻 Author

**Rajasanthosh G.**

GitHub: [Rajasanthosh-28](https://github.com/Rajasanthosh-28)

---

⭐ Developed as part of the Oasis Infobyte Java Development Internship.
