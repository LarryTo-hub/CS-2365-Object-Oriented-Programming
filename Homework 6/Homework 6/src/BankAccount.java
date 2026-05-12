/**
 * BankAccount.java
 * Abstract class representing a bank account.
 * Tracks balance, transactions, interest, and service charges.
 */
public abstract class BankAccount {
    // Balance of the account
    protected float balance;
    // Number of deposits made
    protected int numDeposits;
    // Number of withdrawals made
    protected int numWithdrawals;
    // Annual interest rate
    protected float annualInterest;
    // Monthly service charge
    protected float serviceCharge;

    /**
     * Constructor: initializes balance and interest rate.
     * @param balance Initial account balance
     * @param annualInterest Annual interest rate
     */
    public BankAccount(float balance, float annualInterest) {
        this.balance = balance; // Initiate account balance
        this.annualInterest = annualInterest; // Set yearly interest rate
        this.numDeposits = 0; // Deposit counter
        this.numWithdrawals = 0; // Withdrawal counter
        this.serviceCharge = 0.0f; // Monthly charge
    }

    /**
     * Adds funds and increments deposit count.
     * @param amount Money to deposit
     */
    public void deposit(float amount) {
        balance += amount; // Add to balance
        numDeposits++; // Record deposit
    }

    /**
     * Subtracts funds and increments withdrawal count.
     * @param amount Money to withdraw
     */
    public void withdrawal(float amount) {
        balance -= amount; // Subtract from balance
        numWithdrawals++; // Record withdrawal
    }

    /**
     * Calculates and applies monthly interest.
     */
    public void calculateInterest() {
        float monthlyInterestRate = annualInterest / 12; // Find monthly rate
        float monthlyInterest = balance * monthlyInterestRate; // Calculate interest
        balance += monthlyInterest; // Update balance
    }

    /**
     * Deducts charges, applies interest, resets counters.
     */
    public void monthlyProcess() {
        balance -= serviceCharge; // Remove service charges
        calculateInterest();
        numDeposits = 0; // Reset deposit count
        numWithdrawals = 0; // Reset withdrawal count
        serviceCharge = 0.0f; // Reset service charge
    }
}
