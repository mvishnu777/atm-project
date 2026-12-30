package javaapplication43;

import java.util.Scanner;

public class ATMBankingSystem {

    private static final int ATM_PIN = 1234;
    private static final int MAX_LOGIN_ATTEMPTS = 3;
    private static final int MAX_TRANSACTIONS = 10;

    private static double balance = 10000.00;
    private static final String[] transactionHistory = new String[MAX_TRANSACTIONS];
    private static int transactionCount = 0;

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("       WELCOME TO MY ATM");
        System.out.println("================================");

        if (login()) {
            showMenu();
        } else {
            System.out.println("Too many incorrect attempts. Your session has ended.");
        }

        scanner.close();
    }

    private static boolean login() {
        for (int attempt = 1; attempt <= MAX_LOGIN_ATTEMPTS; attempt++) {
            System.out.print("Enter your 4-digit PIN: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter numbers only.");
                scanner.next();
                attempt--;
                continue;
            }

            int enteredPin = scanner.nextInt();

            if (enteredPin == ATM_PIN) {
                System.out.println("\nLogin successful. Welcome!");
                return true;
            }

            System.out.println("Incorrect PIN. Attempts remaining: "
                    + (MAX_LOGIN_ATTEMPTS - attempt));
        }

        return false;
    }

    private static void showMenu() {
        int choice = 0;

        while (choice != 5) {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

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
                    System.out.println("Thank you for using our ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Please select a valid option.");
            }
        }
    }

    private static void checkBalance() {
        System.out.printf("Your current balance is: Rs. %.2f%n", balance);
    }

    private static void depositMoney() {
        if (!hasTransactionSpace()) {
            return;
        }

        System.out.print("Enter amount to deposit: Rs. ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Please enter a valid amount.");
            scanner.next();
            return;
        }

        double amount = scanner.nextDouble();
        if (!isValidAmount(amount)) {
            System.out.println("Amount must be a positive, valid number.");
            return;
        }

        balance += amount;
        transactionHistory[transactionCount++] = String.format("Deposited: +Rs. %.2f", amount);
        System.out.printf("Rs. %.2f deposited successfully.%n", amount);
        checkBalance();
    }

    private static void withdrawMoney() {
        if (!hasTransactionSpace()) {
            return;
        }

        System.out.print("Enter amount to withdraw: Rs. ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Please enter a valid amount.");
            scanner.next();
            return;
        }

        double amount = scanner.nextDouble();
        if (!isValidAmount(amount)) {
            System.out.println("Amount must be a positive, valid number.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance. Withdrawal cancelled.");
            return;
        }

        balance -= amount;
        transactionHistory[transactionCount++] = String.format("Withdrawn: -Rs. %.2f", amount);
        System.out.printf("Please collect your Rs. %.2f.%n", amount);
        checkBalance();
    }

    private static void showTransactionHistory() {
        System.out.println("\n====== TRANSACTION HISTORY ======");

        if (transactionCount == 0) {
            System.out.println("No transactions have been made yet.");
            return;
        }

        for (int i = 0; i < transactionCount; i++) {
            System.out.println((i + 1) + ". " + transactionHistory[i]);
        }
    }

    private static boolean hasTransactionSpace() {
        if (transactionCount >= MAX_TRANSACTIONS) {
            System.out.println("Transaction history is full. No more transactions can be recorded.");
            return false;
        }
        return true;
    }

    private static boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }
}
