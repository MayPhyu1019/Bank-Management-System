# Bank Management System

## Overview

The **Bank Management System** is a Java-based desktop application developed to manage banking operations across multiple branches. It provides different levels of access for Global Admins, Local Admins, and Staff to manage customers, employees, transactions, and branch activities.

The project was developed using Java and Eclipse IDE, with Java Swing for the graphical user interface and MySQL for database management. It uses JDBC to connect the Java application to a centralized database.

## Features

- **User Login** – Authenticate users based on their assigned roles.
- **Global Admin Management** – View and manage bank-wide customer, staff, transaction, and report information.
- **Local Admin Management** – Manage branch-specific customers, staff, transactions, and reports.
- **Customer Management** – View and manage customer information for each branch.
- **Staff Management** – Add and manage branch employees.
- **Branch Management** – Support banking operations across multiple branches.
- **Transfer Management** – Create and record inter-branch money transfers.
- **Transaction History** – View and track transfer records.
- **Report Generation** – View transaction reports and filter records by date.
- **Staff Dashboard** – Allow staff to create and view transfer records.

## Technologies Used

- Java
- Java Swing (Graphical User Interface)
- MySQL (Database Management)
- JDBC (Java Database Connectivity)
- Eclipse IDE
- MySQL Workbench (Database Management Tool)

## Project Structure

Bank-Management-System/  
│  
├── src/  
│   ├── admin/  
│   │   ├── Login.java  
│   │   ├── GlobalAdmin.java  
│   │   ├── LocalAdminA.java  
│   │   ├── LocalAdminB.java  
│   │   ├── Staff_dashboard.java  
│   │   ├── Client.java  
│   │   ├── Staff.java  
│   │   ├── Transfer.java  
│   │   ├── View_transfer.java  
│   │   ├── Add_transfer.java  
│   │   ├── Report.java  
│   │   ├── branchA_client.java  
│   │   ├── branchA_staff.java  
│   │   ├── branchA_transfer.java  
│   │   ├── branchA_report.java  
│   │   ├── branchB_client.java  
│   │   ├── branchB_staff.java  
│   │   ├── branchB_transfer.java  
│   │   └── branchB_report.java  
│   │  
│   ├── icon/  
│   │   └── images.png  
│   │  
│   └── module-info.java  
│  
├── bin/  
├── .classpath  
├── .project  
├── .settings/  
├── Bank_management.txt  
└── README.md  

## How to Run

1. Install the Java Development Kit (JDK).
2. Install Eclipse IDE.
3. Install MySQL Server and MySQL Workbench.
4. Download or clone this repository.
5. Open Eclipse IDE.
6. Select **File → Import → Existing Projects into Workspace**.
7. Select the downloaded project folder.
8. Create the MySQL database named `bank_management`.
9. Import the provided database script (`Bank_management.txt`) into MySQL. Make sure its database name matches `bank_management`.
10. Add the MySQL Connector/J library to the project.
11. Check and configure the database connection URL, username, and password in the Java source files.
12. Run `Login.java` to start the application.
13. Select the appropriate role and log in to explore the system.

## Contributors

Mg Hein Htat Aung (Nova86X), Ma May Phyu Sin Thant (MayPhyu1019), Mg Swan Htet (swan1910163)

## Project Purpose

This project was developed as part of a university academic project to apply Java programming, graphical user interface development, database management, and JDBC connectivity in a practical banking system.

It demonstrates how different user roles can manage banking operations across multiple branches using a centralized database.

---

**Note:** This is an academic project intended for educational and demonstration purposes.
