# ATM Banking System (Java)

A simple, console-based ATM simulation written in Java. This project is designed for learning core Java concepts such as methods, loops, arrays, conditions, switch statements, and input validation.

## Features

- PIN login with a maximum of three attempts
- Check account balance
- Deposit money
- Withdraw money after checking the available balance
- View transaction history
- Store up to ten successful transactions
- Validate menu choices and monetary input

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
- A terminal or command prompt (or an IDE such as VS Code, IntelliJ IDEA, or Eclipse)

## Compile and run

Run these commands from the repository's root folder:

```bash
javac -d out src/javaapplication43/ATMBankingSystem.java
java -cp out javaapplication43.ATMBankingSystem
```

## Demo details

- PIN: `1234`
- Starting balance: `Rs. 10,000.00`
- Maximum login attempts: `3`
- Maximum transaction records: `10`

These are sample values for a classroom/demo project only.

## How the program works

1. `main()` displays the welcome message and calls `login()`.
2. `login()` compares the entered PIN with the demo PIN. The user gets up to three attempts.
3. After a successful login, `showMenu()` displays the available ATM operations.
4. The selected menu option calls the relevant method.
5. Deposits increase the balance and are stored as positive numbers in the transaction array.
6. Withdrawals reduce the balance and are stored as negative numbers.
7. `showTransactionHistory()` uses the sign of each stored number to identify the transaction type.
8. Choosing Exit ends the program.

## Main methods

| Method | Purpose |
|---|---|
| `main()` | Starts the application and controls the login-to-menu flow |
| `login()` | Checks the PIN and limits login attempts |
| `showMenu()` | Displays the menu and handles the selected option |
| `checkBalance()` | Displays the current balance |
| `depositMoney()` | Validates a deposit, updates the balance, and records it |
| `withdrawMoney()` | Validates a withdrawal and checks available funds |
| `showTransactionHistory()` | Displays the recorded deposits and withdrawals |
| `hasTransactionSpace()` | Checks whether another transaction can be recorded |
| `isValidAmount()` | Rejects invalid monetary amounts |

## Authentication and credential handling

This is a standalone Java console program. It does not communicate with a server or an external authentication provider.

- The demo PIN is stored directly in the source code as the `ATM_PIN` constant.
- The program reads the entered PIN using `Scanner` and compares it locally with `String.equals()`.
- There are no API requests, HTTP authentication headers, access tokens, refresh tokens, JWTs, cookies, or server-side sessions.
- The login state is represented by the boolean result returned from `login()`. If it returns `true`, the menu is shown.

## Important limitations

This project is an educational simulation, not real banking software.

- The PIN is hardcoded and is not hashed or securely stored.
- The balance and transaction history are held in memory and reset when the program closes.
- There is no database, real bank account, encryption, network connection, or server-side authorization.
- A production banking application needs secure server-side authentication, protected credential storage, encrypted communication, authorization, audit logs, and persistent transaction processing.

Do not use this demo PIN or this program to protect real money or personal financial information.

## Java concepts practised

Classes, static fields, constants, methods, arrays, loops, if/else, switch, Scanner, return values, and basic input validation.
