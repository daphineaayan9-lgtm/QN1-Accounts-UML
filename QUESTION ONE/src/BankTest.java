package src;

public class BankTest {
    public static void main(String[] args) {
        // Create customer
        Customer customer = new Customer("John Doe", "C001");
        
        // Create accounts with different parameters
        SavingsAccount savings = new SavingsAccount("SA001", 1000000, customer, 5.0);
        CurrentAccount current = new CurrentAccount("CA001", 500000, customer, 200000);
        
        // Add accounts to customer
        customer.addAccount(savings);
        customer.addAccount(current);
        
        // Test SavingsAccount operations
        System.out.println("=== Testing SavingsAccount ===");
        savings.deposit(200000);      // Deposit UGX 200,000
        savings.withdraw(500000);      // Withdraw UGX 500,000
        savings.addInterest();         // Add 5% interest
        System.out.println(savings.generateStatement());
        
        // Test CurrentAccount operations
        System.out.println("\n=== Testing CurrentAccount ===");
        current.withdraw(600000);      // Withdraw within overdraft limit
        current.withdraw(200000);      // Attempt withdrawal exceeding limit
        System.out.println(current.generateStatement());
        
        // Display customer total worth
        System.out.println("\n=== Customer Total Worth ===");
        System.out.println("Total worth: UGX " + customer.totalWorth());
    }
}