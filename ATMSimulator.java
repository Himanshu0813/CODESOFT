package java_internship_projects;

import java.util.InputMismatchException;
import java.util.Scanner;

// BankAccount class represents a bank account with basic operations
class BankAccount {

    private double balance; // Stores the current balance

    // Constructor to initialize the account with an initial balance
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // Getter for current balance
    public double getBalance() {
        return balance;
    }

    // Withdraw method
    public boolean withdraw(double amount) throws IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive!");
        } else if (amount > balance) {
            throw new IllegalArgumentException("Insufficient Balance!");
        }
        balance -= amount; 
        return true;
    }

    // Deposit method
    public boolean deposit(double amount) throws IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive!");
        }
        balance += amount; // Add amount
        return true;
    }
}

// Main ATM Simulator class
public class ATMSimulator {

    // Method to display ATM menu options
    public static void showMenu() {
        System.out.println("==================ATM-----Menu===================");
        System.out.println("1. CHECK BALANCE");
        System.out.println("2. WITHDRAW MONEY");
        System.out.println("3. DEPOSIT MONEY");
        System.out.println("4. EXIT ATM");
        System.out.print("Enter your choice: ");
    }

    // waitForSeconds Method: method to pause execution for a few seconds:-
    public static void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000); // Convert seconds to milliseconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // display method
    public static void checkBalance(BankAccount account) {
        System.out.println("Your current balance: " + account.getBalance());
    }

    // withdrawMoney method to handle withdrawal operation
    public static void withdrawMoney(Scanner scn, BankAccount account) {
        try {
            System.out.print("Enter amount to withdraw: ");
            double amount = scn.nextDouble();
            if (account.withdraw(amount)) { 
                System.out.println("Withdrawal successful");
                System.out.println("Remaining balance: " + account.getBalance());
            }
        } catch (InputMismatchException e) {
            // Handles non-numeric input
            System.out.println("Invalid input! Please enter a numeric value.");
            scn.nextLine(); // Clear invalid input from scanner
        } catch (IllegalArgumentException e) {
            // Handles invalid withdrawal amount or insufficient balance
            System.out.println(e.getMessage());
        }
    }

    // depositMoney method to handle deposit operation
    public static void depositMoney(Scanner scn, BankAccount account) {
        try {
            System.out.print("Enter amount to deposit: ");
            double amount = scn.nextDouble(); // Read user input
            if (account.deposit(amount)) { // Attempt deposit
                System.out.println("Deposit successful");
                System.out.println("Current balance: " + account.getBalance());
            }
        } catch (InputMismatchException e) {
            // Handles non-numeric input
            System.out.println("Invalid input! Please enter a numeric value.");
            scn.nextLine(); // Clear invalid input from scanner
        } catch (IllegalArgumentException e) {
            // Handles invalid deposit amount
            System.out.println(e.getMessage());
        }
    }

    // exitATM method to display exit message
    public static void exitATM() {
        System.out.println("Thank you for using ATM! GOOD BYE!!!");
    }

    // Main method
    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in); // Scanner to read user input
        BankAccount account = new BankAccount(1000.00); // Initialize account with ₹1000

        System.out.println("========= Welcome to the ATM Simulator =========");

        boolean exit = false; // Flag to control menu loop

        // Loop until the user chooses to exit
        while (!exit) {
            showMenu(); // Display menu

            try {
                int choice = scn.nextInt();

               
                switch (choice) {
                    case 1:
                        checkBalance(account); // Show balance
                        waitForSeconds(2);
                        break;

                    case 2:
                        withdrawMoney(scn, account); // Perform withdrawal
                        waitForSeconds(2);
                        break;

                    case 3:
                        depositMoney(scn, account); // Perform deposit
                        waitForSeconds(2);
                        break;

                    case 4:
                        exitATM(); // Exit message
                        exit = true; // Stop the loop
                        break;

                    default:
                        System.out.println("⚠️ Invalid choice! Please enter a number between 1 and 4.");
                }

            } catch (InputMismatchException e) {
                // Handles non-integer menu choice
                System.out.println("Invalid input! Please enter a valid menu number (1-4).");
                scn.nextLine(); // Clear invalid input
            } catch (Exception e) {
                // Handles any other unexpected exceptions
                System.out.println("Unexpected error occurred: " + e.getMessage());
            }
        }

        scn.close(); // Close scanner to release resources
    }
}
