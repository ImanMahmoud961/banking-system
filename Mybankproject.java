
package com.mycompany.mybankproject;

/**
 *
 * @author DELL
 */
public class Mybankproject {

    public static void main(String[] args) {
         
        Bank bank = new Bank("Future Bank", "FB");
        System.out.println("🚀 Initializing Banking System...");

        // Create sample customers
        Customer customer1 = new Customer("CUST001", "John Smith", "john.smith@email.com", "+1-555-0101", "123 Main St, New York, NY");
        Customer customer2  = new Customer("CUST002", "Sarah Johnson", "sarah.johnson@email.com", "+1-555-0102", "456 Oak Ave, Los Angeles, CA");
        Customer customer3 = new Customer("CUST003", "Michael Brown", "michael.brown@email.com", "+1-555-0103", "789 Pine Rd, Chicago, IL");

        bank.customers.add(customer1);
        bank.customers.add(customer2);
        bank.customers.add(customer3);

        // Create sample accounts
        SavingsAccount savings1 = new SavingsAccount("FB001001", "John Smith", 5000.0, 2.5);
        CurrentAccount current1 = new CurrentAccount("FB001002", "John Smith", 2000.0, 1000.0);
        SavingsAccount savings2 = new SavingsAccount("FB001003", "Sarah Johnson", 7500.0, 3.0);
        CurrentAccount current2 = new CurrentAccount("FB001004", "Michael Brown", 1500.0, 500.0);

        // Add accounts to bank and customers
        bank.accounts.put("FB001001", savings1);
        bank.accounts.put("FB001002", current1);
        bank.accounts.put("FB001003", savings2);
        bank.accounts.put("FB001004", current2);

        customer1.addAccount(savings1);
        customer1.addAccount(current1);
        customer2.addAccount(savings2);
        customer3.addAccount(current2);

        // Sample transactions
        savings1.deposit(1000.0);
        current1.withdraw(300.0);
        savings2.addInterest();
        current2.deposit(500.0);

        System.out.println("✅ Sample data loaded successfully!");

        bank.showMainMenu();
    }
}
