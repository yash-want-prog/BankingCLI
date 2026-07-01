# Banking Management System (CLI)

A Java-based Banking Management System built using Object-Oriented Programming principles with persistent cloud database storage using PostgreSQL (Neon).

## Features

- Admin and Customer Login
- Customer Registration
- Role-Based Access Control (RBAC)
- Balance Inquiry
- Fund Transfer
- Transaction History
- Cheque Book Request & Approval
- Cloud Database Integration using PostgreSQL
- JDBC-based Data Persistence

## Tech Stack

- Java
- PostgreSQL (Neon)
- JDBC
- Maven
- Git & GitHub

## Project Structure

```
src/
├── database
├── entity
├── repository
├── service
└── main
```

## Database

The project uses a cloud-hosted PostgreSQL database on Neon.

Tables:
- users
- transactions
- cheque_book_requests

## Getting Started

### Clone the repository

```bash
git clone https://github.com/yash-want-prog/BankingCLI.git
```

### Navigate to the project

```bash
cd BankingCLI
```

### Install dependencies

```bash
mvn clean install
```

### Configure Database

Update the database credentials in:

```
DBConnection.java
```

### Run

Run the `Main.java` file.

## Future Improvements

- Password Hashing (BCrypt)
- Account Number Generation
- Interest Calculation
- Transaction Search & Filters
- Spring Boot REST API
- Docker Deployment

## Author

**Yashwant Jadhav**

- GitHub: https://github.com/yash-want-prog
- LinkedIn: https://linkedin.com/in/yashwant-jadhav
