<div align="center">
  
# 🏦 Premium Bank Management System 🚀

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen.svg?logo=spring)](https://spring.io/projects/spring-boot)
[![Java 17](https://img.shields.io/badge/Java-17-blue.svg?logo=java)](https://adoptium.net/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue.svg?logo=mysql)](https://www.mysql.com/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

*A comprehensive, full-stack object-oriented programming experiment that simulates a modern, enterprise-grade banking platform.*

</div>

---

## 📖 Table of Contents
1. [Overview](#-overview)
2. [Key Features](#-key-features)
3. [Technology Stack](#-technology-stack)
4. [System Architecture](#-system-architecture)
5. [Database Schema](#-database-schema)
6. [Design Patterns Implemented](#-design-patterns-implemented)
7. [Comprehensive API Documentation](#-comprehensive-api-documentation)
8. [Installation & Setup](#-installation--setup)
9. [Project Structure](#-project-structure)
10. [Usage Guide](#-usage-guide)
11. [Roadmap](#-roadmap)
12. [Contributing](#-contributing)
13. [License & Author](#-license--author)

---

## 🌟 Overview

The **Premium Bank Management System** is a full-stack web application designed to handle the complex, real-world requirements of a modern banking institution. Built completely from the ground up, the system features a robust **Spring Boot (Java 17)** backend with JPA/Hibernate managing relational data in MySQL. 

On the client side, it utilizes a highly responsive, custom-built **Glassmorphism UI** using raw HTML, CSS3, and JavaScript—demonstrating how beautiful, interactive web applications can be constructed without relying heavily on heavyweight frontend frameworks like React or Angular.

This project was originally built as a rigorous Object-Oriented Programming (OOP) experiment to explore data abstraction, inheritance, design patterns, and RESTful API development.

---

## ✨ Key Features

### 💻 Client-Side (Frontend)
*   **Stunning Glassmorphism Design:** A premium, dark-mode focused aesthetic using CSS variables, blurred backdrops, and gradient glows.
*   **Dynamic Dashboard:** Real-time summary of total balances, active loans, and recent transactions.
*   **Single Page Application (SPA) feel:** Seamless tab switching between Accounts, Cards, Loans, and Payments without page reloads using vanilla JS.
*   **Asynchronous Updates:** Fetch API is utilized heavily to keep the UI in sync with the backend asynchronously.
*   **Custom Toast Notifications:** Elegant success and error handling directly in the user interface.

### ⚙️ Server-Side (Backend)
*   **RESTful Architecture:** Clean and standard API endpoints.
*   **Robust Exception Handling:** Global exception handling using `@ControllerAdvice` for robust error propagation to the client.
*   **Secure Transactions:** Service layer logic that enforces ACID properties, ensures sufficient balance before withdrawals/transfers, and prevents race conditions.
*   **Strategy Pattern Integration:** Different payment gateways (UPI, Credit Card, Net Banking) are implemented using the Strategy Design Pattern.
*   **Entity Mapping:** Complex ORM mappings including One-to-Many, Many-to-One, and Enumerations.

---

## 🛠 Technology Stack

| Component | Technology / Framework | Usage |
| :--- | :--- | :--- |
| **Language** | Java 17 | Core backend logic, OOP concepts. |
| **Framework** | Spring Boot 3.2.5 | Application context, embedded Tomcat, REST controllers. |
| **Data Access** | Spring Data JPA (Hibernate) | ORM layer, repository abstractions. |
| **Database** | MySQL | Relational data persistence. |
| **Build Tool** | Maven | Dependency management and build automation. |
| **Frontend UI** | HTML5 / CSS3 | Structure and Glassmorphism styling. |
| **Frontend Logic**| Vanilla JavaScript (ES6+) | DOM manipulation and Fetch API calls. |
| **Icons** | FontAwesome 6 | Vector icons utilized throughout the dashboard. |

---

## 📐 System Architecture

The application is structured using a standard Multi-tier (N-tier) Architecture:

1.  **Presentation Layer (Client):** `index.html` communicating via JSON over HTTP.
2.  **Controller Layer (API):** Spring `@RestController` classes intercepting HTTP requests and mapping them to services.
3.  **Service Layer (Business Logic):** Contains business rules, validations, and the implementation of design patterns (like Strategy for Payments).
4.  **Data Access Layer (Repository):** Spring Data JPA Interfaces extending `JpaRepository`.
5.  **Database Layer:** MySQL Database.

---

## 🗄 Database Schema

The core entities modeled in the database include:

```mermaid
erDiagram
    ACCOUNT ||--o{ TRANSACTION : has
    ACCOUNT ||--o{ CARD : issues
    ACCOUNT ||--o{ LOAN : applies_for
    ACCOUNT ||--o{ PAYMENT : makes
    CUSTOMER ||--o{ ACCOUNT : owns
    
    CUSTOMER {
        Long id
        String name
        String email
        String phone
    }
    ACCOUNT {
        String accountNo
        Double balance
        String status
        AccountType type
    }
    TRANSACTION {
        Long id
        Double amount
        Date date
        TransactionType type
    }
    CARD {
        String cardId
        String cardNumber
        String cardType
        Date expiryDate
        String status
    }
    LOAN {
        String loanId
        Double amount
        String loanType
        String status
    }
```

---

## 🧩 Design Patterns Implemented

1.  **Strategy Pattern (`PaymentGateway`):**
    *   Used to define a family of payment algorithms (UPI, Net Banking, Card).
    *   Allows the payment method to vary independently from clients that use it.
2.  **Repository Pattern (`Spring Data JPA`):**
    *   Abstracts the data store, allowing business logic to interact with interfaces rather than concrete database access code.
3.  **MVC (Model-View-Controller):**
    *   Strict separation of data models (`@Entity`), API routing (`@RestController`), and the frontend view (`index.html`).
4.  **Singleton Pattern:**
    *   Spring manages services and controllers as singletons within the Application Context.

---

## 📡 Comprehensive API Documentation

### Accounts
| Method | Endpoint | Description | Payload Example |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/accounts` | Retrieve all accounts | - |
| `POST` | `/api/accounts/{id}/deposit` | Deposit funds | `{ "amount": 500 }` |
| `POST` | `/api/accounts/{id}/withdraw` | Withdraw funds | `{ "amount": 200 }` |
| `POST` | `/api/accounts/{id}/transfer` | Transfer to another account| `{ "toAccountNo": "123", "amount": 100 }` |

### Transactions
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/accounts/{id}/transactions` | Get recent transaction history for an account |

### Cards
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/accounts/{id}/cards` | View active/blocked cards |
| `POST` | `/api/accounts/{id}/cards` | Request a new card issuance |
| `POST` | `/api/cards/{cardId}/block` | Instantly block a specific card |

### Loans
| Method | Endpoint | Description | Payload Example |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/accounts/{id}/loans` | List active loans | - |
| `POST` | `/api/accounts/{id}/loan` | Apply for a new loan | `{ "amount": 5000, "type": "HOME" }` |
| `POST` | `/api/loans/{id}/pay` | Pay an EMI towards a loan | `{ "amount": 500 }` |

### Payments
| Method | Endpoint | Description | Payload Example |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/accounts/{id}/payments` | List payment history | - |
| `POST` | `/api/accounts/{id}/payments` | Process a new payment | `{ "amount": 150, "gateway": "UPI" }` |

---

## 🚀 Installation & Setup

Follow these steps to get the project running locally.

### Prerequisites
*   **Java 17** installed and configured in your `PATH`.
*   **Maven** installed (or use the provided `mvnw` wrapper).
*   **MySQL Server** installed and running on default port `3306`.

### 1. Clone the Repository
```bash
git clone https://github.com/akshatXD-hash/Bank-Application.git
cd Bank-Application
```

### 2. Configure the Database
Log into your MySQL server and create a database:
```sql
CREATE DATABASE bankdb;
```

Update your `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bankdb
spring.datasource.username=root
spring.datasource.password=your_secure_password

# Hibernate settings
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 3. Build the Project
Use Maven to clean the target folder, download dependencies, and compile the code:
```bash
mvn clean install
```

### 4. Run the Application
Start the embedded Tomcat server:
```bash
mvn spring-boot:run
```
*The application will seed initial mock data (if configured) and start on `http://localhost:8080`.*

---

## 📁 Project Structure

```text
Bank-Application/
├── src/
│   ├── main/
│   │   ├── java/com/bank/
│   │   │   ├── config/       # Configurations and Data Seeders
│   │   │   ├── controller/   # REST API Endpoints
│   │   │   ├── exception/    # Custom Exceptions & Global Handlers
│   │   │   ├── model/        # JPA Entities (Account, Card, Loan, etc.)
│   │   │   ├── repository/   # Spring Data JPA Interfaces
│   │   │   └── service/      # Business Logic & Strategies
│   │   └── resources/
│   │       ├── static/       
│   │       │   └── index.html # The main Glassmorphism UI
│   │       └── application.properties # Spring Boot configs
│   └── test/                 # Unit and Integration Tests
├── pom.xml                   # Maven Dependencies
└── README.md                 # Project Documentation
```

---

## 💡 Usage Guide

1. **Dashboard Overview:** Open `http://localhost:8080` in your browser. The app will automatically fetch the seeded account data.
2. **Account Actions:** Navigate to the "Accounts" tab. Click the "Deposit" or "Withdraw" buttons. A prompt will ask for the amount, and the UI will automatically refresh the balances.
3. **Card Management:** Go to "Cards". You can view existing mock cards or click the dashed "Request New Card" box to issue a new one dynamically.
4. **Loan Payments:** Under the "Loans" tab, you can request a massive loan (e.g., $100,000 for HOME) and then pay it off in chunks using the "Pay EMI" button.

---

## 🗺 Roadmap

- [ ] **Authentication & Authorization:** Integrate Spring Security and JWT for real user logins.
- [ ] **Admin Portal UI:** Build out the Admin tab to view system-wide analytics and manage users.
- [ ] **Export to PDF:** Add a feature to download transaction history and reports as PDF files.
- [ ] **Dockerization:** Create a `Dockerfile` and `docker-compose.yml` for instant 1-click deployments.
- [ ] **Unit Testing:** Increase JUnit/Mockito coverage across the Service layer.

---

## 🤝 Contributing

Contributions are what make the open source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License & Author

Distributed under the MIT License. See `LICENSE` for more information.

**Author:** Akshat  
**GitHub:** [@akshatXD-hash](https://github.com/akshatXD-hash)  
**Project Link:** [Bank-Application](https://github.com/akshatXD-hash/Bank-Application)

---
<p align="center">
  <i>Built with ❤️ using Spring Boot & Vanilla Web Technologies</i>
</p>
