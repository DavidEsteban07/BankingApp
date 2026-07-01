package org.example;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to the Bank");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        if (!bank.login(username, password)) {
            System.out.println("Invalid credentials.");
            return;
        }

        System.out.println("Login successful!");
        boolean isAdmin = username.equals("admin");

        while (running) {
            if (isAdmin) {
                System.out.println("\n1. Add account");
                System.out.println("2. Exit");
            } else {
                System.out.println("\n1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Transfer");
                System.out.println("4. Exit");
            }

            System.out.print("Choose option: ");
            String option = scanner.nextLine();

            if (isAdmin && option.equals("1")) {
                System.out.print("New username: ");
                String newUser = scanner.nextLine();
                System.out.print("New password: ");
                String newPass = scanner.nextLine();
                System.out.print("Account number: ");
                String newAccNum = scanner.nextLine();
                bank.addAccount(new Account(newUser,
                        newPass,
                        newAccNum));
                System.out.println("Account created!");

            } else if (!isAdmin && option.equals("1")) {
                System.out.print("Amount: ");
                double amount = Double.parseDouble(
                        scanner.nextLine());
                Account acc = bank.findAccount(username);
                if (acc != null) acc.deposit(amount);

            } else if (!isAdmin && option.equals("2")) {
                System.out.print("Amount: ");
                double amount = Double.parseDouble(
                        scanner.nextLine());
                Account acc = bank.findAccount(username);
                if (acc != null) acc.withdraw(amount);

            } else if (!isAdmin && option.equals("3")) {
                System.out.print("Target account number: ");
                String targetAcc = scanner.nextLine();
                System.out.print("Amount: ");
                double amount = Double.parseDouble(
                        scanner.nextLine());
                Account source = bank.findAccount(username);
                Account target = bank.findAccount(targetAcc);
                if (source != null && target != null) {
                    source.transfer(target, amount);
                } else {
                    System.out.println("Account not found.");
                }
            } else {
                running = false;
            }
        }
        System.out.println("Goodbye!");
        scanner.close();
    }
}