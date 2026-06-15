# Employee Management System using JDBC and PostgreSQL

## Overview

This project is a Java-based Employee Management System developed using JDBC and PostgreSQL. The application follows a layered architecture consisting of Controller, DAO, Entity, and Database Connection layers to perform CRUD operations efficiently.

The project demonstrates how Java applications communicate with relational databases using JDBC, Prepared Statements, and PostgreSQL.

---

## Features

✅ Add Employee

✅ Update Employee

✅ Delete Employee

✅ Fetch Employee by ID

✅ Fetch All Employees

---

## Technologies Used

- Java
- JDBC
- PostgreSQL
- Maven
- Eclipse IDE

---

## Project Architecture

```text
User
 ↓
EmployeeController
 ↓
EmployeeDao
 ↓
GetConnection
 ↓
PostgreSQL Database
```

---

## Package Structure

```text
src/main/java
│
├── com.esp.employee_management_system
│   ├── controller
│   │   ├── EmployeeController.java
│   │   └── EmployeeController1.java
│   │
│   ├── dao
│   │   └── EmployeeDao.java
│   │
│   └── entity
│       └── Employee.java
│
└── com.qsp.employee_management_system
    └── connection
        └── GetConnection.java
```

---

## CRUD Operations

### Create
Insert new employee records into PostgreSQL.

### Read
Retrieve employee details by ID and fetch all employee records.

### Update
Modify employee information stored in the database.

### Delete
Remove employee records from the database.

---

## Database Connectivity

The application uses JDBC to establish a connection with PostgreSQL through a dedicated connection utility class.

Connection Flow:

```text
Controller
 ↓
DAO Layer
 ↓
GetConnection
 ↓
PostgreSQL
```

---

## Learning Outcomes

- JDBC Fundamentals
- PostgreSQL Integration
- CRUD Operations
- Layered Architecture
- DAO Pattern
- Database Connectivity
- Maven Project Structure

---

## Author

Harsha Vardhan
