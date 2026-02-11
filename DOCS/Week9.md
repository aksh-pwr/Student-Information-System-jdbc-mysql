# 📘 Student Management System – Technical Documentation

## 1️⃣ Project Overview
The Student Management System is a backend application developed using Java and JDBC.  
It performs CRUD operations and uses **Apache DBCP Connection Pooling** to simulate enterprise-level database handling.

## 2️⃣ Architecture Overview

### 🔹 Layered Architecture

1. Model Layer – Represents database entities  
2. DAO Layer – Handles database operations  
3. Config Layer – Manages database connection pooling  
4. Main Layer – Executes application logic  


## 3️⃣ Class Explanation

### ✅ Student.java (Model Class)

Represents the students table.

Fields:
- id
- studentId
- firstName
- lastName
- email
- department
- enrollmentDate

Purpose:
Maps Java object to MySQL table (POJO).

### ✅ DBConnectionPool.java (Configuration Class)

Uses Apache DBCP to manage database connections efficiently.

Responsibilities:
- Create DataSource
- Reuse database connections
- Improve performance
- Avoid connection leaks

### ✅ StudentDAO.java (Data Access Object)

Handles database CRUD operations.

Methods:

| Method | Description |
|--------|-------------|
| addStudent() | Insert student into DB |
| getAllStudents() | Fetch all students |
| updateStudentEmail() | Update student email |
| deleteStudent() | Delete student by ID |

### ✅ MainApp.java

Entry point of the application.  
Used for testing DAO operations.

## 4️⃣ Connection Pooling Explanation

### ❌ Without Pooling:
- Every query creates a new DB connection
- Slow and heavy
- Not production ready

### ✅ With Pooling:
- Connections are reused
- Faster performance
- Industry standard approach

## 5️⃣ Error Handling Strategy

- Try-with-resources for auto closing connections
- SQL Exception handling
- Logging messages for debugging

## 6️⃣ Tools & Libraries

| Tool | Purpose |
|------|----------|
| MySQL | Database |
| JDBC | DB communication |
| Apache DBCP2 | Connection pooling |
| Commons Pool2 | Object pooling |
| Eclipse | IDE |

## 7️⃣ Testing

Tested operations:

- Insert student
- Retrieve student list
- Update email
- Delete student

## 8️⃣ Future Scope

- Spring Boot REST API
- React Frontend
- JWT Authentication
- Deployment on AWS / Render
- CI/CD Pipeline
- Unit Testing (JUnit)

## 9️⃣ Conclusion

This project demonstrates real-world backend development practices including layered architecture, connection pooling, and database integration.  
It is suitable for internship and fresher job portfolio showcase.