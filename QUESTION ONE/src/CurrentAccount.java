package src;
//import Statement;

public class CurrentAccount extends Account implements Statement {
    private double overdraftLimit;
    
    public CurrentAccount(String accountNumber, double balance, 
                         Customer customer, double overdraftLimit) {
        super(accountNumber, balance, customer);
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount >= -overdraftLimit) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawal successful. New balance: " + getBalance());
        } else {
            System.out.println("Withdrawal denied! Overdraft limit exceeded.");
        }
    }
    
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(getBalance() + amount);
            System.out.println("Deposit successful. New balance: " + getBalance());
        }
    }
}