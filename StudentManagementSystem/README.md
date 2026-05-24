
# Console-Based Student Management System

## Project Overview

Console-based **Student Management System** developed using **Java, JDBC, and MySQL**. The application enables efficient management of student records through complete **CRUD (Create, Read, Update, Delete)** operations while following **Object-Oriented Programming (OOP)** principles and the **DAO (Data Access Object)** architecture.

This project demonstrates:
- Database connectivity using JDBC
- Structured code organization
- Exception handling
- User interaction through a menu-driven CLI application

---

# Features

- Add new student records
- View student details by ID
- Update existing student information
- Delete student records
- Display all students
- MySQL database integration using JDBC
- DAO (Data Access Object) design pattern
- Prepared Statements for secure database operations
- Exception handling and input validation
- Menu-driven console interface

---

# Tech Stack

| Technology      | Description                     |
|-----------------|---------------------------------|
| Language        | Java                            |
| Database        | MySQL                           |
| Connectivity    | JDBC                            |
| IDE             | Eclipse / IntelliJ IDEA / VS Code |
| Architecture    | DAO Pattern                     |
| Version Control | Git & GitHub                    |

---

# Project Structure

```bash
StudentManagementSystem/
│
├── DB/
│   └── StudentDB.java
│
├── Student/
│   └── Student.java
│
├── StudentDAO/
│   └── StudentDAO.java
│
├── System/
│   └── Main.java
│
├── screenshots/
│   ├── Main.png
│   └── DataBase.png
│
└── README.md
```

---

# Database Setup

## Step 1: Create Database

```sql
CREATE DATABASE student_management;
```

## Step 2: Use Database

```sql
USE student_management;
```

## Step 3: Create Student Table

```sql
CREATE TABLE student (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    age VARCHAR(10),
    email VARCHAR(100),
    dob DATE,
    phone VARCHAR(15),
    address VARCHAR(255),
    branch VARCHAR(100)
);
```

---

# Configure Database Connection

Open `StudentDB.java` and update your MySQL credentials:

```java
private static final String Url = "jdbc:mysql://localhost:3306/student_management";
private static final String User = "your_username";
private static final String Password = "your_password";
```

---

# How to Run the Project

## Clone the Repository

```bash
git clone https://github.com/Madhan-D-01/StudentManagementSystem.git
```

## Open in IDE

Import the project into:
- Eclipse
- IntelliJ IDEA
- VS Code (with Java extensions)

## Add MySQL JDBC Driver

Download and add:

```bash
mysql-connector-j.jar
```

to the project build path.

## Run the Application

Run:

```bash
Main.java
```

---

# Sample Menu

```text
--- Student Management System ---

1. Create Student
2. Update Student
3. View Student
4. Delete Student
5. List All Students
6. Exit
```

---

# Concepts Used

- Object-Oriented Programming (OOP)
- JDBC Connectivity
- CRUD Operations
- DAO Design Pattern
- Exception Handling
- Collections Framework
- Date Parsing and Formatting
- Prepared Statements
- Menu-Driven Application Design

---

# Security & Best Practices

- Used Prepared Statements to prevent SQL Injection
- Applied try-with-resources for automatic resource management
- Structured code into separate packages for maintainability

---

# Future Enhancements

- GUI using Java Swing or JavaFX
- Web version using Spring Boot
- Authentication system
- Search and filter functionality
- Export student records to Excel/PDF
- REST API integration

---
# Screenshots

## Main Menu

![Main Menu](screenshots/Main.png)

---

## Add Student

![DataBase](screenshots/DataBase.png)

---
# Author

## Madhan D

**Java Developer**  
Passionate about Backend Development and Software Engineering

---
