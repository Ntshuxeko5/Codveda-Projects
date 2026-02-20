package com;

public class BankAccount {

    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful.");
        } else {
            System.out.println("Invalid Deposit Amount.");
        }
    }

    public void withdraw(double amount) {

        if (amount > balance) {
            System.out.println("Insufficient Funds.");
        }
        else if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount.");
        }
        else {
            balance -= amount;
            System.out.println("Withdrawal Successful.");
        }
    }

    public void checkBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: R" + balance);
    }
}

