# BankAccount - Encapsulation

## Description

This Java program demonstrates the concept of **Encapsulation** and **Data Hiding** using a `BankAccount` class.

The class contains private attributes for the account number and balance. Public getter and setter methods are used to access and modify the balance safely.

## Concepts Used

- **Encapsulation** – Wrapping data and methods inside a class.
- **Data Hiding** – Keeping variables private so they cannot be accessed directly from outside the class.
- **Getter Method** – Used to read the value of a private variable.
- **Setter Method** – Used to modify the value of a private variable.
- **Validation** – Prevents the balance from becoming negative.

## Class Structure

### BankAccount

The `BankAccount` class contains:

- `accountNumber` – Stores the account number.
- `balance` – Stores the account balance.
- `getAccountNumber()` – Returns the account number.
- `getBalance()` – Returns the current balance.
- `setBalance()` – Updates the balance after checking that it is not negative.

## Example

```text
Account Number: BA101
Balance: 5000.0
New Balance: 7500.0
Balance cannot be negative.
Final Balance: 7500.0
```

## How to Run

1. Save the program as `Main.java`.
2. Open the terminal in the project folder.
3. Compile the program:

```bash
javac Main.java
```

4. Run the program:

```bash
java Main
```

## Learning Objective

This exercise helps understand how **encapsulation**, **private attributes**, **getter/setter methods**, and **data validation** are implemented in Java.