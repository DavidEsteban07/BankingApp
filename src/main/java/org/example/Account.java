package org.example;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Account {
    private String username;
    private String password;
    private double balance;
    private String accountNumber;

public Account(String username, String password,
               String accountNumber) {
    this.username = username;
    this.password = password;
    this.accountNumber = accountNumber;
    this.balance = 0.0;
}
    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        this.balance += amount;
        System.out.println("Deposit successful. " +
                "New balance: " + this.balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || this.balance < amount) {
            System.out.println("Insufficient funds.");
            return false;
        }
        this.balance -= amount;
        System.out.println("Withdrawal successful. " +
                "New balance: " + this.balance);
        return true;
    }

    public boolean transfer(Account target, double amount) {
        if (this.withdraw(amount)) {
            target.deposit(amount);
            System.out.println("Transfer successful.");
            return true;
        }
        System.out.println("Transfer failed.");
        return false;
    }
}
