package com.oibsip.atm;

import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner scanner;
    private Account currentAccount;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        System.out.println("=================================");
        System.out.println("          WELCOME TO ATM");
        System.out.println("=================================");

        if (!login()) {
            System.out.println();
            System.out.println("Too many failed attempts.");
            System.out.println("Access denied.");
            return;
        }

        showMenu();
    }

    private boolean login() {

        int attempts = 0;

        while (attempts < 3) {

            System.out.print("Enter User ID: ");
            String userId = scanner.nextLine();

            System.out.print("Enter PIN: ");
            int pin;

            try {

                pin = Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("PIN must be numeric.");
                attempts++;
                System.out.println(
                        "Attempts remaining: " + (3 - attempts)
                );
                System.out.println();

                continue;
            }

            Account account = bank.getAccount(userId, pin);

            if (account != null) {

                currentAccount = account;

                System.out.println();
                System.out.println("Login successful!");
                System.out.println("Welcome, " + userId);

                return true;
            }

            attempts++;

            System.out.println("Invalid User ID or PIN.");
            System.out.println(
                    "Attempts remaining: " + (3 - attempts)
            );
            System.out.println();
        }

        return false;
    }

    private void showMenu() {

        int choice = 0;

        do {

            System.out.println();
            System.out.println("=================================");
            System.out.println("            ATM MENU");
            System.out.println("=================================");
            System.out.println("1. Check Balance");
            System.out.println("2. Transaction History");
            System.out.println("3. Withdraw");
            System.out.println("4. Deposit");
            System.out.println("5. Transfer");
            System.out.println("6. Quit");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");

            try {

                choice = Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    checkBalance();
                    break;

                case 2:
                    showTransactionHistory();
                    break;

                case 3:
                    withdraw();
                    break;

                case 4:
                    deposit();
                    break;

                case 5:
                    transfer();
                    break;

                case 6:
                    System.out.println();
                    System.out.println("Thank you for using ATM.");
                    System.out.println("Have a nice day!");
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Please select 1-6."
                    );
            }

        } while (choice != 6);
    }

    private void checkBalance() {

        System.out.println();
        System.out.println("========== ACCOUNT BALANCE ==========");
        System.out.println(
                "Account Holder : " + currentAccount.getUserId()
        );
        System.out.println(
                "Current Balance: ₹" + currentAccount.getBalance()
        );
        System.out.println("=====================================");
    }

    private void showTransactionHistory() {

        System.out.println();
        System.out.println("========== TRANSACTION HISTORY ==========");

        if (currentAccount.getTransactions().isEmpty()) {

            System.out.println("No transactions found.");

        } else {

            for (Transaction transaction :
                    currentAccount.getTransactions()) {

                System.out.println(transaction);
            }
        }

        System.out.println("=========================================");
    }

    private void withdraw() {

        System.out.print("Enter amount to withdraw: ");

        double amount;

        try {

            amount = Double.parseDouble(scanner.nextLine());

        } catch (NumberFormatException e) {

            System.out.println("Invalid amount.");
            return;
        }

        if (amount <= 0) {

            System.out.println(
                    "Amount must be greater than zero."
            );
            return;
        }

        if (amount > currentAccount.getBalance()) {

            System.out.println("Insufficient Funds.");
            return;
        }

        double newBalance =
                currentAccount.getBalance() - amount;

        currentAccount.setBalance(newBalance);

        currentAccount.addTransaction(
                new Transaction(
                        "WITHDRAW",
                        amount,
                        "Cash withdrawn"
                )
        );

        System.out.println("Withdrawal successful.");
        System.out.println(
                "Current Balance: ₹" + newBalance
        );
    }

    private void deposit() {

        System.out.print("Enter amount to deposit: ");

        double amount;

        try {

            amount = Double.parseDouble(scanner.nextLine());

        } catch (NumberFormatException e) {

            System.out.println("Invalid amount.");
            return;
        }

        if (amount <= 0) {

            System.out.println(
                    "Amount must be greater than zero."
            );
            return;
        }

        double newBalance =
                currentAccount.getBalance() + amount;

        currentAccount.setBalance(newBalance);

        currentAccount.addTransaction(
                new Transaction(
                        "DEPOSIT",
                        amount,
                        "Cash deposited"
                )
        );

        System.out.println("Deposit successful.");
        System.out.println(
                "Current Balance: ₹" + newBalance
        );
    }

    private void transfer() {

        System.out.print("Enter recipient User ID: ");

        String recipientId = scanner.nextLine();

        Account recipient =
                bank.findAccount(recipientId);

        if (recipient == null) {

            System.out.println(
                    "Recipient account not found."
            );
            return;
        }

        if (recipient == currentAccount) {

            System.out.println(
                    "Cannot transfer to your own account."
            );
            return;
        }

        System.out.print("Enter amount to transfer: ");

        double amount;

        try {

            amount = Double.parseDouble(scanner.nextLine());

        } catch (NumberFormatException e) {

            System.out.println("Invalid amount.");
            return;
        }

        if (amount <= 0) {

            System.out.println(
                    "Amount must be greater than zero."
            );
            return;
        }

        if (amount > currentAccount.getBalance()) {

            System.out.println("Insufficient Funds.");
            return;
        }

        currentAccount.setBalance(
                currentAccount.getBalance() - amount
        );

        recipient.setBalance(
                recipient.getBalance() + amount
        );

        currentAccount.addTransaction(
                new Transaction(
                        "TRANSFER",
                        amount,
                        "Transferred to " + recipientId
                )
        );

        recipient.addTransaction(
                new Transaction(
                        "TRANSFER RECEIVED",
                        amount,
                        "Received from "
                                + currentAccount.getUserId()
                )
        );

        System.out.println("Transfer successful.");
        System.out.println(
                "Current Balance: ₹"
                        + currentAccount.getBalance()
        );
    }
}