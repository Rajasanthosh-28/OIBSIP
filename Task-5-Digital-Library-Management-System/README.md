\# Digital Library Management System



A web-based Digital Library Management System developed as part of the \*\*Oasis Infobyte Java Development Internship (OIBSIP) – Task 5\*\*.



The application provides separate Admin and User functionalities to manage books, members, book issues, returns, reservations and overdue fines.



\## Technologies Used



\- Java 21

\- Spring Boot

\- Spring Data JPA

\- Spring Security

\- MySQL

\- HTML5

\- CSS3

\- JavaScript

\- Maven

\- IntelliJ IDEA



\## Features



\### Admin

\- Secure admin login

\- Add, update and delete books

\- Manage library members

\- View issued books and due dates

\- View and manage overdue fines

\- Mark fines as paid

\- Manage book reservations

\- View and manage user queries



\### User

\- User registration and login

\- Browse available books

\- Search books by title or author

\- Issue books

\- Return issued books

\- View borrowing history

\- Reserve unavailable books

\- View fines



\### Fine Management

\- Automatic overdue fine calculation

\- Fine rate: ₹5 per overdue day

\- Admin can mark fines as paid



\## Project Structure



```text

Task-5-Digital-Library-Management-System/

│

├── backend/

│   └── library-backend/

│       ├── src/

│       └── pom.xml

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



\## Database Configuration



Create a MySQL database:



```sql

CREATE DATABASE library\_db;

```



Configure the following environment variables before running the backend:



```text

DB\_PASSWORD=your\_mysql\_password

ADMIN\_EMAIL=your\_admin\_email

ADMIN\_PASSWORD=your\_admin\_password

```



The application uses environment variables for database and admin credentials.



\## How to Run



1\. Install Java 21 or a compatible Java version.

2\. Install MySQL and start the MySQL server.

3\. Create the `library\_db` database.

4\. Configure the required environment variables.

5\. Open the `backend/library-backend` project in IntelliJ IDEA.

6\. Allow Maven to download the dependencies.

7\. Run `LibraryBackendApplication.java`.

8\. Open the application in your browser:



```text

http://localhost:8080/

```



\## Screenshots



\### Home Page

!\[Home Page](screenshots/01-home.png)



\### Registration Page

!\[Registration Page](screenshots/02-registration.png)



\### User Dashboard

!\[User Dashboard](screenshots/03-user-dashboard.png)



\### Admin Dashboard

!\[Admin Dashboard](screenshots/04-admin-dashboard.png)



\### Library Management

!\[Library Management](screenshots/05-library-management.png)



\## Internship



\*\*Organization:\*\* Oasis Infobyte  

\*\*Internship:\*\* Java Development Internship  

\*\*Task:\*\* Task 5 – Digital Library Management System



\## Developer



\*\*Rajasanthosh G.\*\*



GitHub: \[Rajasanthosh-28](https://github.com/Rajasanthosh-28)

