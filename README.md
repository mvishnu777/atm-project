# ATM Banking System (Java)

A beginner-friendly, console-based ATM simulation built using Java. It demonstrates basic object-oriented program organization, input validation, conditional statements, loops, arrays, and methods.

## Features

- PIN-based login with a maximum of three incorrect attempts
- Check the current account balance
- Deposit money
- Withdraw money with an insufficient-balance check
- View the last 10 recorded transactions
- Validate menu choices and monetary amounts
- Display a clear message when the session ends

## Project structure

```
atm-project/
├── README.md
└── src/
    └── javaapplication43/
        └── ATMBankingSystem.java
```

## Requirements

- Java Development Kit (JDK) 8 or later
- Terminal, Command Prompt, or an IDE such as IntelliJ IDEA, Eclipse, or VS Code

## Run the program

From the repository root, compile the source file:

```bash
javac -d out src/javaapplication43/ATMBankingSystem.java
```

Run it with:

```bash
java -cp out javaapplication43.ATMBankingSystem
```

## Demo login

- Demo PIN: `1234`
- Initial balance: `Rs. 10,000.00`
- Maximum login attempts: `3`
- Transaction history capacity: `10`

This PIN and balance are sample values for a learning project only.

## Program components

| Component | Responsibility |
|---|---|
| `main()` | Displays the welcome message, starts login, and opens the menu after successful login |
| `login()` | Reads and checks the demo PIN and limits incorrect attempts |
| `showMenu()` | Displays the options and routes the selected action |
| `checkBalance()` | Prints the current balance |
| `depositMoney()` | Validates and adds a deposit |
| `withdrawMoney()` | Validates a withdrawal and checks available funds |
| `showTransactionHistory()` | Displays recorded deposits and withdrawals |
| `hasTransactionSpace()` | Prevents adding more than ten transaction records |
| `isValidAmount()` | Rejects zero, negative, infinite, and NaN amounts |

## Application flow

1. The application displays a welcome message.
2. The user enters the demo PIN.
3. The program compares the entered PIN with the locally defined `ATM_PIN`.
4. If the PIN is correct, the ATM menu appears; otherwise, the user gets up to three attempts.
5. The user selects an operation.
6. The program validates input, updates the in-memory balance, and records successful deposits or withdrawals.
7. Selecting Exit ends the session.

## Authentication and credential handling

This project uses a simple local PIN check:

- The demo PIN is stored in the Java source as the `ATM_PIN` constant.
- The entered PIN is read using `Scanner`.
- The program compares the entered value directly with `ATM_PIN`.
- No network request or external authentication service is involved.

**There are no API credentials, access tokens, refresh tokens, JWTs, cookies, or server-side sessions in this application.** It is a standalone console program, not a client-server banking application.

## Important security limitations

This is an educational simulation, not production banking software:

- The PIN is hardcoded and is not securely hashed or stored.
- The balance and transaction history exist only in memory and reset when the program exits.
- There is no real bank account, database, encryption, network communication, or server-side authorization.
- A real banking system needs secure server-side authentication, protected credential storage, encrypted communication, authorization checks, audit logging, and persistent transaction handling.

Do not use this demo PIN or this program to protect real money or personal financial information.

## Concepts demonstrated

Java methods, static fields, constants, arrays, loops, switch statements, conditional logic, Scanner input, formatted output, and basic validation.
