# ATM Banking System (Java)

A basic console-based ATM Banking System created using Java. This project uses beginner-level Java concepts such as variables, arrays, loops, if/else conditions, switch statements, and Scanner input.

## Features

- PIN verification with three attempts
- Check account balance
- Deposit money
- Withdraw money
- View transaction history
- Exit the ATM system

## Project structure

```
atm-project/
├── README.md
└── src/
    └── javaapplication43/
        └── ATMBankingSystem.java
```

## Requirements

- JDK 8 or later
- VS Code, IntelliJ IDEA, Eclipse, or a terminal

## Compile and run

From the project root folder:

```bash
javac -d out src/javaapplication43/ATMBankingSystem.java
java -cp out javaapplication43.ATMBankingSystem
```

## Demo details

- PIN: `1234`
- Starting balance: `Rs. 10,000`
- Maximum login attempts: 3
- Maximum transaction records: 10

## Program flow

1. The program asks the user to enter the PIN.
2. The user gets three attempts to enter the correct PIN.
3. After successful login, the ATM menu is displayed.
4. The user can check balance, deposit money, withdraw money, or view transaction history.
5. The program ends when the user selects option 5.

## How transaction history works

The program uses a `double[]` array to store transactions.

- Positive value means deposit.
- Negative value means withdrawal.
- The `count` variable tracks how many transactions are stored.

## Authentication notes

This is a simple local demonstration. The PIN is stored in the Java source code and checked using String comparison. There is no database, server, API, JWT, access token, or refresh token. The balance and transaction history are stored in memory and reset when the program exits.

This project is for learning Java only. It is not suitable for real banking or storing real financial information.

## Java concepts used

- Variables and data types
- Scanner
- while loop and for loop
- if/else conditions
- switch statement
- Arrays
- Basic input validation
