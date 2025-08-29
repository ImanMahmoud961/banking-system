package com.mycompany.mybankproject;

public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNo, String ownerName, double balance, double interestRate) {
        super(accountNo, ownerName, balance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        balance += balance * interestRate;
    }
}

