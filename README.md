# Java Banking System (Console Application)

This project is a simple banking system developed in Java using object-oriented programming concepts.  
The application runs in the console and allows users to create accounts, deposit, withdraw, transfer money, and manage bank accounts.

The goal of this project is to practice core Java concepts such as classes, inheritance, encapsulation, collections, and basic system organization.

## Features

- Create a bank account
- Deposit money into an account
- Withdraw money from an account
- Transfer money between accounts
- List all registered accounts
- Search for an account by number
- Remove an account from the system

## Project Structure

```
.
├── Main.java
├── Banco.java
├── Conta.java
├── ContaCorrente.java
└── Cliente.java
```

### Main.java
Responsible for the user interface and menu interaction. It controls the application flow and calls the banking operations.

### Banco.java
Manages the list of accounts and provides methods for:
- Adding accounts
- Searching accounts
- Removing accounts
- Listing accounts
- Performing transfers

### Conta.java
Base class that represents a bank account. It contains the main attributes and methods such as:
- deposit
- withdraw
- show account information

### ContaCorrente.java
Represents a checking account and extends the `Conta` class.

### Cliente.java
Represents the account holder and stores the customer's basic information such as name and CPF.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList (Java Collections)
- Console-based interaction

## How to Run

1. Clone the repository

```
git clone https://github.com/your-username/your-repository.git
```

2. Navigate to the project folder

```
cd your-repository
```

3. Compile the project

```
javac Main.java
```

4. Run the application

```
java Main
```

## Learning Goals

This project was created to practice:

- Object-Oriented Programming
- Class design
- Inheritance
- Encapsulation
- Basic system logic
- Java collections

## Future Improvements

Possible improvements for the project:

- Implement account types (Savings, Business, etc.)
- Add better input validation
- Persist data using files or a database
- Create a graphical interface
- Implement authentication for users

## Author

Developed by Guilherme as part of Java learning and backend development practice.
