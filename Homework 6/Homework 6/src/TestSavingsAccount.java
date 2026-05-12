/**
 * TestSavingsAccount.java
 * Driver class to test BankAccount and SavingsAccount functionality.
 */
public class TestSavingsAccount {
    /**
     * Main method: entry point for program execution.
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        // Create savings account with $100 and 5% annual interest
        SavingsAccount account1 = new SavingsAccount(100.0f, 0.05f);

        System.out.println("=== Account 1 Test ===");
        System.out.println("Initial balance: $100");
        System.out.println("Account active: " + account1.isActive());

        // Make deposits
        account1.deposit(25.0f);
        System.out.println("\nAfter $25 deposit, active: " + account1.isActive());

        // Make withdrawals (5 total to test fee)
        for (int i = 1; i <= 5; i++) {
            account1.withdrawal(10.0f);
            System.out.println("Withdrawal " + i + " complete");
        }

        // Process monthly
        account1.monthlyProcess();
        System.out.println("\nAfter monthly process, active: " + account1.isActive());

        // Test inactive account
        System.out.println("\n=== Account 2 Test (Inactive) ===");
        SavingsAccount account2 = new SavingsAccount(20.0f, 0.03f);
        System.out.println("Starting balance: $20");
        System.out.println("Account active: " + account2.isActive());

        // Try to withdraw from inactive account
        account2.withdrawal(5.0f);

        // Deposit to reactivate
        account2.deposit(10.0f);
        System.out.println("\nAfter $10 deposit, active: " + account2.isActive());
    }
}
