# Employee Management System using JDBC

## Project Overview

This project is a Java-based Employee Management System developed using JDBC and MySQL. It performs complete CRUD operations and follows a layered architecture consisting of Controller, DAO, Entity, and Database layers.

## Features

- Add Employee
- Update Employee
- Delete Employee
- Fetch Employee By ID
- Fetch All Employees

## Technologies Used

- Java
- JDBC
- MySQL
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
MySQL Database
```

## Project Structure

```text
src
├── controller
├── dao
├── entity
└── util
```

## Database Operations

### Create
Insert new employee records.

### Read
Fetch employee details by ID or retrieve all employees.

### Update
Modify employee information.

### Delete
Remove employee records from the database.

## JDBC Concepts Implemented

- JDBC Connectivity
- Prepared Statements
- Stored Procedures
- Connection Management
- DAO Design Pattern
- Layered Architecture

## Learning Outcomes

This project helped in understanding:

- Java Database Connectivity
- SQL Query Execution
- Secure Database Operations using Prepared Statements
- Separation of Concerns using DAO Pattern
- Database-driven Application Development

## Author

Harsha Vardhan
