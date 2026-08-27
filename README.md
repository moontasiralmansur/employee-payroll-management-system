# Employee Payroll Management System

A Java-based Employee Payroll Management System with a graphical user interface for managing employee records.

## Academic Context

This is an academic project developed as part of my coursework at the University of Liberal Arts Bangladesh (ULAB). I am preserving my academic projects on GitHub as a record of my learning journey, coursework, and progression throughout my studies.

This repository is intended for educational and archival purposes.

## Academic Information

- **Author:** Moontasir Al Mansur
- **Institution:** University of Liberal Arts Bangladesh (ULAB)
- **Course:** CSE1302 (Data Structures Lab)

## Project Overview

This project is a desktop CRUD application for managing employee records. Each employee record contains an ID, name, job role, and salary. The application uses a Java Swing GUI, and employee records are managed through the GUI and persisted locally using JSON.

## Features

- **Add Employee** - add a new employee with an auto-generated unique ID, name, job role, and salary
- **Search Employee** - search by employee ID or partial name
- **Edit Employee** - update the name, job role, and salary of an existing employee
- **Delete Employee** - remove an employee by ID with a confirmation dialog
- **Display All Employees** - view all employees in a table sorted by ID, with a refresh option
- **About** - shows project information
- **Exit** - closes the application

## Technologies Used

- Java
- Java Swing
- Maven
- Gson 2.10.1
- JSON

## Data Structures Used

This project was developed for the Data Structures Lab course, and the data structures used are a core part of the implementation:

- **Singly Linked List** - used as the core in-memory structure for employee records.
- **Linked List Node** - used to connect employee records within the linked list.
- **ArrayList** - used for search results, employee snapshots, and JSON serialization/deserialization.
- **Array** - used for table column names and row data in the employee display.
- **Bubble Sort** - used to sort employee records by ID before displaying/saving them.

## Requirements

- JDK 21
- Maven
- No database is required

Gson is managed through Maven, so users do not need to manually download the Gson JAR.

## How to Run

1. Install JDK 21.
2. Install Maven.
3. Clone the repository.
4. Navigate into the project directory:

```
cd employee-payroll-management-system
```

5. Build the project:

```
mvn clean package
```

6. Run the application by opening the project in IntelliJ IDEA and running the `MainWindow` class.

Run the application from the project directory so that it can find `data/employees.json`.

## How Data Is Stored

- Employee records are stored in `data/employees.json`.
- The repository contains `data/employees.json` with an empty JSON array (`[]`).
- Employee records are created and stored when the application is used.
- No database is required.
- The file is used as the project's local persistent data store.
- Real personal information should not be committed to a public repository.

## GUI Overview

The application uses Java Swing. The main window shows a menu of buttons, and each operation opens its own window:

- Add Employee
- Search Employee
- Edit Employee
- Delete Employee
- Display All Employees
- About

## Project Structure

```
employee-payroll-management-system/
├── pom.xml
├── .gitignore
├── README.md
├── data/
│   └── employees.json
└── src/
    └── main/
        ├── java/com/epms/
        │   ├── MainWindow.java
        │   ├── AboutEMPSWindow.java
        │   ├── AddEmployeeWindow.java
        │   ├── EditEmployeeWindow.java
        │   ├── DeleteEmployeeWindow.java
        │   ├── SearchEmployeeWindow.java
        │   ├── DisplayAllEmployeesWindow.java
        │   ├── Employee.java
        │   ├── EmployeeNode.java
        │   ├── EmployeeLinkedList.java
        │   └── JSONFileHandler.java
        └── resources/
            └── META-INF/
                └── MANIFEST.MF
```

## Limitations

- Desktop GUI application
- JSON-based storage
- No authentication
- No database
- No multi-user support
- Developed as an academic project

## Future Improvement Possibilities

- Add a database for persistent storage
- Add authentication and user roles
- Add more payroll-specific calculations and reporting
- Improve GUI design
- Add automated tests
