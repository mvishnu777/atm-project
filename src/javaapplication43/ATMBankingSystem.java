package javaapplication43;

import java.util.Scanner;

public class ATMBankingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String pin = "1234";
        int attempts = 3;
        double balance = 10000;
        double transaction[] = new double[10];
        int count = 0;

        // PIN verification
        while (attempts > 0) {
            System.out.print("Enter your PIN: ");
            String userPin = sc.next();

            if (userPin.equals(pin)) {
                System.out.println("Login Successful!");
                break;
            } else {
                attempts--;
                System.out.println("Incorrect PIN!");

                if (attempts > 0) {
                    System.out.println("Attempts Remaining: " + attempts);
                }
            }
        }

        if (attempts == 0) {
            System.out.println("Your ATM account is temporarily locked.");
            sc.close();
            return;
        }

        System.out.println("Welcome to ATM Banking System.");

        int choice = 0;

        // Display the ATM menu until the user selects Exit
        while (choice != 5) {

            System.out.println("\nATM MENU");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid Choice! Please select a valid option.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.printf("Current Balance: Rs. %.2f%n", balance);
                    break;

                case 2:
                    if (count == 10) {
                        System.out.println("Transaction History Full!");
                        break;
                    }

                    System.out.print("Enter deposit amount: ");

                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid deposit amount!");
                        sc.next();
                        break;
                    }

                    double deposit = sc.nextDouble();

                    if (deposit <= 0 || !Double.isFinite(deposit)) {
                        System.out.println("Invalid deposit amount!");
                    } else {
                        balance = balance + deposit;
                        transaction[count] = deposit;
                        count++;

                        System.out.println("Deposit Successful!");
                        System.out.printf("Deposited Amount: Rs. %.2f%n", deposit);
                        System.out.printf("Updated Balance: Rs. %.2f%n", balance);
                    }
                    break;

                case 3:
                    if (count == 10) {
                        System.out.println("Transaction History Full!");
                        break;
                    }

                    System.out.print("Enter withdrawal amount: ");

                    if (!sc.hasNextDouble()) {
                        System.out.println("Invalid withdrawal amount!");
                        sc.next();
                        break;
                    }

                    double withdraw = sc.nextDouble();

                    if (withdraw <= 0 || !Double.isFinite(withdraw)) {
                        System.out.println("Invalid withdrawal amount!");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient Balance!");
                        System.out.printf("Available Balance: Rs. %.2f%n", balance);
                    } else {
                        balance = balance - withdraw;
                        transaction[count] = -withdraw;
                        count++;

                        System.out.println("Withdrawal Successful!");
                        System.out.printf("Withdrawn Amount: Rs. %.2f%n", withdraw);
                        System.out.printf("Remaining Balance: Rs. %.2f%n", balance);
                    }
                    break;

                case 4:
                    System.out.println("\nTRANSACTION HISTORY");

                    if (count == 0) {
                        System.out.println("No Transactions Available!");
                    } else {
                        for (int i = 0; i < count; i++) {

                            if (transaction[i] > 0) {
                                System.out.printf("%d. Deposit: Rs. %.2f%n",
                                        i + 1, transaction[i]);
                            } else {
                                System.out.printf("%d. Withdraw: Rs. %.2f%n",
                                        i + 1, -transaction[i]);
                            }
                        }
                    }

                    System.out.printf("Current Balance: Rs. %.2f%n", balance);
                    break;

                case 5:
                    System.out.println("Thank you for using our ATM Banking System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 5.");
            }
        }

        sc.close();
    }
}
