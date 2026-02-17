package com.cherepanov.lections_3.incapsulation;

import java.util.Random;

public class BankAccount {

    private String accountId;
    private String accountPassword;
    private double balance = 0;

    public void deposit(String accountId, double deposit) {
        if (isAccountAvailable(accountId)) {
            balance += deposit;
        } else {
            System.out.println("AccountID is not available");
        }
    }

    public void withdraw(String accountId, String accountPassword, double withdraw) {
        if (!isAccountAvailable(accountId)) {
            System.out.println("AccountID is not available");
            return;
        }

        if (!isAccountIdAndPasswordMatch(accountId, accountPassword)) {
            System.out.println("AccountId and password not match.");
            return;
        }

        if (!isMoneyEnoughToWithdraw(withdraw)) {
            System.out.println("Withdraw amount not enough to withdraw.");
            return;
        }

        System.out.println(String.format("Withdraw from account %s - %s money", accountId, accountPassword));
    }

    private boolean isAccountAvailable(String accountId) {
        return accountId.contains("A");
    }

    private boolean isAccountIdAndPasswordMatch(String accountId, String accountPassword) {
        return accountId.contains("A") && accountPassword.contains("A");
    }

    private boolean isMoneyEnoughToWithdraw(double withdraw) {
        return balance >= withdraw;
    }
}
