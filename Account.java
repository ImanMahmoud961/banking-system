package com.mycompany.mybankproject;

public abstract class Account {
    protected String accountNo;
    protected String ownerName;
    protected double balance;

    public Account(String accountNo, String ownerName, double balance) {
        this.accountNo = accountNo;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public double getBalance() {
        return balance;
    }
}
