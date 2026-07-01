package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {
    private Account account;
    private Account targetAccount;

    @BeforeEach
    public void setUp() {
        account = new Account("user1", "pass1", "001");
        account.setBalance(1000.0);
        targetAccount = new Account("user2", "pass2", "002");
        targetAccount.setBalance(500.0);
    }

    @Test
    public void testDepositSuccessful() {
        assertTrue(account.deposit(500.0));
        assertEquals(1500.0, account.getBalance());
    }

    @Test
    public void testDepositInvalidAmount() {
        assertFalse(account.deposit(-100.0));
    }

    @Test
    public void testWithdrawSuccessful() {
        assertTrue(account.withdraw(500.0));
        assertEquals(500.0, account.getBalance());
    }

    @Test
    public void testWithdrawInsufficientFunds() {
        assertFalse(account.withdraw(2000.0));
    }

    @Test
    public void testTransferSuccessful() {
        assertTrue(account.transfer(targetAccount, 300.0));
        assertEquals(700.0, account.getBalance());
        assertEquals(800.0, targetAccount.getBalance());
    }

    @Test
    public void testTransferInsufficientFunds() {
        assertFalse(account.transfer(targetAccount, 5000.0));
    }
}