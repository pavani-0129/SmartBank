
# SmartBank – Java Banking Management System

## Overview
SmartBank is a console-based banking management application developed using Java. It allows users to create and manage bank accounts, perform transactions, and securely access account operations using a PIN.

## Features
- Create multiple bank accounts
- Deposit money
- Withdraw money
- Check account balance
- PIN-based account verification
- View transaction history
- Search for accounts
- Delete accounts (only when balance is zero)
- Input validation
- Save account data to a file
- Load account data after restarting the application

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- Encapsulation
- ArrayList
- Java Serialization
- File Handling
- Exception Handling

## Project Structure
```text
SmartBank/
├── SmartBank.java
├── BankAccount.java
├── accounts.dat
└── README.md
```

## How to Run

1. Install the Java Development Kit (JDK).
2. Open the project folder in the terminal.
3. Compile the source files:

```bash
javac SmartBank.java BankAccount.java
```

4. Run the application:

```bash
java SmartBank
```

## Learning Outcomes
- Applied object-oriented programming concepts.
- Implemented multiple account management.
- Practiced collections and file handling.
- Implemented exception and input validation.
- Built a persistent console-based application.

## Note
This is an educational project and is not intended for real banking transactions.
