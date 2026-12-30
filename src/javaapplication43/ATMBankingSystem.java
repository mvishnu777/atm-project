package javaapplication43;

import java.util.Scanner;

public class ATMBankingSystem {

    // Basic ATM settings
    private static final String ATM_PIN = "1234";
    private static final int MAX_LOGIN_ATTEMPTS = 3;
    private static final int MAX_TRANSACTIONS = 10;

    // Account details for this demo
    private static double balance = 10000.00;
    private static final double[] transactions = new double[MAX_TRANSACTIONS];
    private static int transactionCount = 0;

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("       ATM BANKING SYSTEM");
        System.out.println("====================================");

        if (login()) {
            System.out.println("\nWelcome to your account!");
            showMenu();
        } else {
            System.out.println("\nYour ATM account is temporarily locked.");
        }

        scanner.close();
        System.out.println("Thank you for using our ATM Banking System!");
    }

    // Checks the PIN and allows up to three attempts.
    private static boolean login() {
        int attemptsLeft = MAX_LOGIN_ATTEMPTS;

        while (attemptsLeft > 0) {
            System.out.print("Enter your PIN: ");
            String enteredPin = scanner.next();

            if (enteredPin.equals(ATM_PIN)) {
                System.out.println("Login successful!");
                return true;
            }

            attemptsLeft--;
            System.out.println("Incorrect PIN!");

            if (attemptsLeft > 0) {
                System.out.println("Attempts remaining: " + attemptsLeft);
            }
        }

        return false;
    }

    // Keeps showing the menu until the user chooses Exit.
    private static void showMenu() {
        int choice = 0;

        while (choice != 5) {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid choice. Please enter a number from 1 to 5.");
                scanner.next();
                continue;
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    showTransactionHistory();
                    break;
                case 5:
                    System.out.println("You have safely exited your account.");
                    break;
                default:
                    System.out.println("Please choose a valid menu option.");
            }
        }
    }

    // Displays the current account balance.
    private static void checkBalance() {
        System.out.printf("Current balance: Rs. %.2f%n", balance);
    }

    // Adds money to the balance and records the deposit.
    private static void depositMoney() {
        if (!hasTransactionSpace()) {
            return;
        }

        System.out.print("Enter deposit amount: Rs. ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid deposit amount. Please enter a number.");
            scanner.next();
            return;
        }

        double amount = scanner.nextDouble();

        if (!isValidAmount(amount)) {
            System.out.println("Please enter an amount greater than zero.");
            return;
        }

        balance += amount;
        transactions[transactionCount] = amount;
        transactionCount++;

        System.out.println("Deposit successful!");
        System.out.printf("Deposited amount: Rs. %.2f%n", amount);
        checkBalance();
    }

    // Checks the available balance before completing a withdrawal.
    private static void withdrawMoney() {
        if (!hasTransactionSpace()) {
            return;
        }

        System.out.print("Enter withdrawal amount: Rs. ");

        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid withdrawal amount. Please enter a number.");
            scanner.next();
            return;
        }

        double amount = scanner.nextDouble();

        if (!isValidAmount(amount)) {
            System.out.println("Please enter an amount greater than zero.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            checkBalance();
            return;
        }

        balance -= amount;
        transactions[transactionCount] = -amount;
        transactionCount++;

        System.out.println("Withdrawal successful!");
        System.out.printf("Withdrawn amount: Rs. %.2f%n", amount);
        checkBalance();
    }

    // Shows deposits as positive values and withdrawals as negative values.
    private static void showTransactionHistory() {
        System.out.println("\n========== TRANSACTION HISTORY ==========");

        if (transactionCount == 0) {
            System.out.println("No transactions have been made yet.");
        } else {
            for (int i = 0; i < transactionCount; i++) {
                double transaction = transactions[i];

                if (transaction > 0) {
                    System.out.printf("%d. Deposit: Rs. %.2f%n", i + 1, transaction);
                } else {
                    System.out.printf("%d. Withdrawal: Rs. %.2f%n", i + 1, -transaction);
                }
            }
        }

        checkBalance();
    }

    // The array can store only ten successful transactions.
    private static boolean hasTransactionSpace() {
        if (transactionCount >= MAX_TRANSACTIONS) {
            System.out.println("Transaction history is full. No more transactions can be added.");
            return false;
        }

        return true;
    }

    // Rejects zero, negative, infinite, and NaN amounts.
    private static boolean isValidAmount(double amount) {
        return amount > 0 && Double.isFinite(amount);
    }
}
