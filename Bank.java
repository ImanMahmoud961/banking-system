package com.mycompany.mybankproject;
import java.util.*;

public class Bank {
    private String name;
    private String code;

    // هنخليهم public عشان نقدر نستخدمهم في Main
    public List<Customer> customers = new ArrayList<>();
    public Map<String, Account> accounts = new HashMap<>();

    public Bank(String name, String code) {
        this.name = name;
        this.code = code;
    }

    public void showMainMenu() {
        System.out.println("=== Welcome to " + name + " (" + code + ") ===");
        System.out.println("1. Add Customer");
        System.out.println("2. View Customers");
        System.out.println("3. Exit");
    }
}

