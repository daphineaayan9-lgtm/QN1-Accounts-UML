package src;
//import Statement;

public class SavingsAccount extends Account implements Statement {
    private double interestRate;
    
    public SavingsAccount(String accountNumber, double balance, 
                         Customer customer, double interestRate) {
        super(accountNumber, balance, customer);
        this.interestRate = interestRate;
    }
    
    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount >= 0) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawal successful. New balance: " + getBalance());
        } else {
            System.out.println("Insufficient funds! Balance cannot go below zero.");
        }
    }
    
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.println("Deposit successful. New balance: " + getBalance());
        }
    }
    
    public void addInterest() {
        double interest = getBalance() * (interestRate / 100);
        setBalance(getBalance() + interest);
        System.out.println("Interest added: " + interest + 
                          ". New balance: " + getBalance());
    }
}