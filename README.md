# 💰 Finance Backend Application

## 📌 Overview
This is a backend application built using Spring Boot to manage financial records such as income and expenses. It provides REST APIs for user management, financial record tracking, and dashboard analytics with role-based access control and persistent storage.

---

## 🚀 Features

### 👤 User Management
- Create users
- Assign roles (ADMIN, ANALYST, VIEWER)
- Manage user status (ACTIVE / INACTIVE)

---

### 💸 Financial Records Management
- Create financial records
- View all records
- Update records
- Delete records
- Filter records by type (INCOME / EXPENSE)

---

### 📊 Dashboard APIs
- Total Income
- Total Expenses
- Net Balance
- Category-wise aggregation

---

### 🔐 Security (Role-Based Access)
- Database-driven authentication
- Basic Authentication using Spring Security
- Role-based authorization using `@PreAuthorize`

| Role | Permissions |
|------|------------|
| ADMIN | Full access (create, update, delete, read) |
| ANALYST | Read + analytics |
| VIEWER | Read-only |

---

## 🧱 Tech Stack
- Java 21
- Spring Boot
- Spring Data JPA (Hibernate)
- Spring Security
- H2 Database (File-based persistence)
- Maven

---

## 📂 Project Structure
controller → REST APIs
service → Business logic
repository → Database layer
model → Entity classes
config → Security configuration
---

## ⚙️ Setup Instructions

1. Clone the repository:
```bash
git clone <your-repo-link>
Open project in IntelliJ / Eclipse
Run the application:
FinanceBackendApplication.java
Server will start at:
http://localhost:8080
🔑 Authentication

Use Basic Authentication:

Field	Value
Username	user email
Password	user password

Example:

admin@test.com / 1234
📡 API Endpoints
👤 User APIs
Method	Endpoint
POST	/users
GET	/users
💸 Financial Records APIs
Method	Endpoint
POST	/records
GET	/records
PUT	/records/{id}
DELETE	/records/{id}
🔍 Filtering
Method	Endpoint
GET	/records/filter?type=INCOME
📊 Dashboard APIs
Method	Endpoint
GET	/records/summary
GET	/records/category-summary
🧪 Sample Request
Create Record
{
  "amount": 5000,
  "type": "INCOME",
  "category": "Salary",
  "date": "2026-04-02",
  "description": "Monthly salary",
  "createdBy": {
    "id": 1
  }
}
🗄️ Data Persistence

The application uses H2 file-based database for persistence.
Data is stored locally and remains available even after application restarts.

⚠️ Assumptions
Basic authentication is used instead of JWT for simplicity
Roles are stored and enforced from database
H2 database is used for development environment
⚖️ Trade-offs
Used H2 instead of production database (MySQL/PostgreSQL)
No pagination implemented (can be added)
Passwords stored in plain text (for simplicity)
🚀 Future Improvements
JWT Authentication
Pagination & Sorting
Password encryption (BCrypt)
Frontend integration (React)
Advanced analytics  (monthly trends)
🏁 Conclusion

This project demonstrates backend development using Spring Boot with secure REST APIs, role-based access control, database persistence, and analytical data processing.
