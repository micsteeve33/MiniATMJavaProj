package javaproj;

import java.util.ArrayList;
import java.util.Scanner;

public class MiniATM {

    static double balance = 1000.00; // starting balance
    static ArrayList<String> history = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Fake Loading Animation
    public static void loading(String message) {
        System.out.print(message);
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(300);
            } catch (Exception e) {}
            System.out.print(".");
        }
        System.out.println("\n");
    }

    // Deposit Money
    public static void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();

        if (amount > 0) {
            loading("Processing deposit");
            balance += amount;
            history.add("Deposited: ₹" + amount);
            System.out.println("✔ Successfully deposited ₹" + amount);
        } else {
            System.out.println("❌ Invalid amount!");
        }
    }

    // Withdraw Money
    public static void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
        } else if (amount > balance) {
            System.out.println("❌ Insufficient balance!");
        } else {
            loading("Processing withdrawal");
            balance -= amount;
            history.add("Withdrawn: ₹" + amount);
            System.out.println("✔ Successfully withdrawn ₹" + amount);
        }
    }

    // Check Balance
    public static void checkBalance() {
        loading("Checking balance");
        System.out.println("💰 Your Current Balance: ₹" + balance);
    }

    // Show Transaction History
    public static void showHistory() {
        System.out.println("\n===== Transaction History =====");
        if (history.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (String record : history) {
                System.out.println("- " + record);
            }
        }
    }

    // ASCII ATM Welcome Screen
    public static void showWelcome() {
        System.out.println("***********************************");
        System.out.println("*       🏧 MINI ATM MACHINE       *");
        System.out.println("***********************************");
        loading("Initializing ATM");
    }

    // MAIN
    public static void main(String[] args) {
        showWelcome();

        while (true) {
            System.out.println("\n========= ATM MENU =========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> checkBalance();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> showHistory();
                case 5 -> {
                    loading("Exiting");
                    System.out.println("Thank you for using MINI ATM! 😊");
                    return;
                }
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
