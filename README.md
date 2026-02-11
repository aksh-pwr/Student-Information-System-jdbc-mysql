# 🎓 Student Management System (Java + JDBC + MySQL)

A production-style Student Management System built using **Core Java, JDBC, MySQL, and Apache DBCP Connection Pooling.  
This project demonstrates CRUD operations, database connection pooling, and clean layered architecture similar to real enterprise applications.

## 🚀 Features

- Add Student
- View All Students
- Update Student Email
- Delete Student
- MySQL Database Integration
- Apache DBCP Connection Pooling
- DAO Layer Architecture
- Model (Entity) Layer
- Configuration Layer

## 🏗️ Project Structure
src/
└── com.sms
├── config
│ └── DBConnectionPool.java
├── dao
│ └── StudentDAO.java
├── model
│ └── Student.java
├── util
│ └── DBConfig.java
└── main
└── MainApp.java


---

## 🛠️ Technologies Used

- Java (JDK 17+)
- JDBC
- MySQL
- Apache DBCP2
- Apache Commons Pool2
- Maven / External JARs
- IntelliJ / Eclipse

## 🗄️ Database Schema
CREATE DATABASE student_management;

USE student_management;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id VARCHAR(20),
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    email VARCHAR(100),
    department VARCHAR(50),
    enrollment_date DATE
);
