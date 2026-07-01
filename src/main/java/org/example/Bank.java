package org.example;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<>();
    private Account adminAccount;

    public Bank(){
        adminAccount = new Account("admin",
                                             "admin123",
                                                       "0000");

    }
    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber()
                    .equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public boolean login(String username, String password) {
        if (adminAccount.getUsername().equals(username) &&
                adminAccount.getPassword().equals(password)) {
            return true;
        }
        for (Account account : accounts) {
            if (account.getUsername().equals(username) &&
                    account.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
}

