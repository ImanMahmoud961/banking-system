package com.mycompany.mybankproject;


import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private String password;
    private String accountNumber;
    private String address;
    private String phone;
    private List<Account> accounts;
    public Customer(String name, String password, String accountNumber, String address, String phone) {
        this.name = name;
        this.password = password;
        this.accountNumber = accountNumber;
        this.address = address;
        this.phone = phone;
          this.accounts = new ArrayList<>(); 
    }

    public Customer(String name, String password) {
        this.name = name;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void displayInfo() {
        System.out.println("Customer Info:");
        System.out.println("Name: " + name);
        System.out.println("Password: " + password);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
                System.out.println("Customer: " + name + " | Account No: " + accountNumber);

    }
      public void addAccount(Account account) {
        accounts.add(account);
                System.out.println("✅ Account added for " + name);

    }

}

  
    