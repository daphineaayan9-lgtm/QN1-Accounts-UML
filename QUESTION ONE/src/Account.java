package src;

public abstract class Account {
    private String accountNumber;
    private double balance;
    private Customer customer;
    
    public Account(String accountNumber, double balance, Customer customer) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customer = customer;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    // Abstract methods to be implemented by child classes
    public abstract void withdraw(double amount);
    public abstract void deposit(double amount);
    
    // Implementing the Statement interface method
    public String generateStatement() {
        return "Account Number: " + accountNumber + 
               ", Current Balance: UGX " + balance;
    }
}