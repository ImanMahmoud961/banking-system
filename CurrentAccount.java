package com.mycompany.mybankproject;

public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNo, String ownerName, double balance, double overdraftLimit) {
        super(accountNo, ownerName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}
