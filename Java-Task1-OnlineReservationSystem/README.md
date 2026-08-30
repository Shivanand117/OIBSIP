# Online Reservation System

## Project Overview

The Online Reservation System is a Java-based desktop application developed to provide basic railway ticket reservation and cancellation functionality.

The application allows users to create an account, log in, search for available trains, view train details, book tickets, generate a unique PNR number, and cancel existing reservations using the PNR.

The application uses Java Swing for the graphical user interface, JDBC for database connectivity, and MySQL for storing users, trains, and reservation information.

---

## Features

- User registration
- User login and authentication
- Dashboard
- Train search
- Train details display
- Departure and expected arrival time
- Passenger information entry
- Class selection
- Journey date validation
- Ticket booking
- Unique PNR generation
- Reservation storage in MySQL
- PNR-based ticket cancellation
- Reservation validation
- Database verification

---

## Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- MySQL Workbench
- Eclipse IDE
- MySQL Connector/J

---

## Architecture

The application follows a simple layered architecture:

```text
User
  ↓
Java Swing GUI
  ↓
DAO Layer
  ↓
JDBC
  ↓
MySQL Database