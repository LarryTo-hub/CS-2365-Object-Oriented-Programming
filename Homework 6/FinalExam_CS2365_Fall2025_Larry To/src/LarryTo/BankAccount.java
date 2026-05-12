/* Create a class named BankAccount with the following fields:
balance - stores the acc balance and initialize it to $50
Method: withdraw(double amount)
performs the following:
1. If ammount <=0, throw an IllegalArgumentException
2. If amount ? balance, throw the custom InsufficentFundsException
 */

package LarryTo;

public class BankAccount {
    private double balance;

    public BankAccount() {
        this.balance = 50.0;  // Initialize balance to $50
    }

    public void withdraw(double amount) {
        // If amount <= 0, throw IllegalArgumentException
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        // If amount > balance, throw InsufficientFundsException
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient funds. Available: $" + balance + ", Requested: $" + amount
            );
        }

        // Perform withdrawal
        balance -= amount;
    }

    // Helper method to check current balance (for testing/demonstration)
    public double getBalance() {
        return balance;
    }
}
