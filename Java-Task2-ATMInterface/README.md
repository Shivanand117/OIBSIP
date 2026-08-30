# ATM Interface

## Java Development Internship — Oasis Infobyte

This project is a console-based ATM Interface developed using Java and Object-Oriented Programming concepts as part of the Oasis Infobyte Java Development Internship.

## Project Overview

The ATM Interface simulates basic banking operations through a console application.

Users can securely log in using their User ID and PIN and perform different banking operations such as checking their balance, viewing transaction history, withdrawing money, depositing money, and transferring money to another account.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Java Collections Framework
- Exception Handling
- Scanner
- LocalDateTime

## Features

### 1. User Authentication

- Login using User ID and PIN
- Maximum 3 incorrect login attempts
- Access is denied after 3 failed attempts

### 2. Check Balance

Users can view their current account balance after successful login.

### 3. Transaction History

Users can view their transaction history, including:

- Deposits
- Withdrawals
- Transfers
- Received transfers

Transaction records are maintained using `ArrayList<Transaction>`.

### 4. Withdraw

Users can withdraw money from their account.

The application validates:

- Amount must be greater than zero
- Available balance must be sufficient
- Insufficient funds are rejected

### 5. Deposit

Users can deposit money into their account.

The application validates that the deposit amount is greater than zero.

### 6. Transfer

Users can transfer money to another registered account.

The application validates:

- Recipient account exists
- User cannot transfer money to their own account
- Transfer amount must be greater than zero
- Sender must have sufficient balance

Both the sender and recipient account balances are updated.

### 7. Transaction Recording

Every successful transaction is recorded with:

- Transaction type
- Amount
- Date and time
- Description

## Project Structure

```text
ATMInterface
│
└── src
    └── com.oibsip.atm
        ├── ATM.java
        ├── Account.java
        ├── Bank.java
        ├── Main.java
        └── Transaction.java