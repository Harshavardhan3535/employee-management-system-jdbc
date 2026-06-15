# Employee Management System using JDBC & PostgreSQL

## Project Overview

This project is a Java-based Employee Management System developed using JDBC and PostgreSQL. The application performs complete CRUD (Create, Read, Update, Delete) operations while following a layered architecture consisting of Controller, DAO, Entity, and Database Connection layers.

## Features

- Add Employee
- Update Employee
- Delete Employee
- Fetch Employee By ID
- Fetch All Employees

## Technologies Used

- Java
- JDBC
- PostgreSQL
- Eclipse IDE
- Prepared Statements
- Stored Procedures

## Architecture

```text
User
 ↓
Controller Layer
 ↓
DAO Layer
 ↓
PostgreSQL Database
```

## Project Structure

```text
src
├── controller
│   └── EmployeeController.java

├── dao
│   └── EmployeeDAO.java

├── entity
│   └── Employee.java

└── util
    └── DBConnection.java
```

## CRUD Operations

### Create
Insert new employee records into the database.

### Read
Retrieve employee details by ID or fetch all employee records.

### Update
Modify existing employee information.

### Delete
Remove employee records from the database.

## JDBC Concepts Implemented

- JDBC Connectivity
- Prepared Statements
- Stored Procedures
- PostgreSQL Integration
- DAO Design Pattern
- Layered Architecture

## Learning Outcomes

Through this project, I gained practical experience in:

- Java Database Connectivity (JDBC)
- PostgreSQL Database Operations
- Secure SQL Execution using Prepared Statements
- Implementing Stored Procedures
- DAO Design Pattern
- Layered Application Development

## Development Environment

- IDE: Eclipse IDE
- Database: PostgreSQL
- Language: Java

## Author

Harsha Vardhan
