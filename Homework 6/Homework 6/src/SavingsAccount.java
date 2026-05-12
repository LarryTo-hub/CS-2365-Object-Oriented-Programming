/**
 * SavingsAccount.java
 * Implements a savings account with active/inactive status.
 * Restricts withdrawals and applies withdrawal charges.
 */
public class SavingsAccount extends BankAccount {
    // true if account balance >= $25
    private boolean status;

    /**
     * Constructor: initializes savings account.
     * @param balance Starting balance
     * @param annualInterest Annual interest rate
     */
    public SavingsAccount(float balance, float annualInterest) {
        super(balance, annualInterest);
        status = balance >= 25.0f; // Account active if balance >= $25
    }

    /**
     * Withdraws funds only if account is active.
     * @param amount Money to withdraw
     */
    public void withdrawal(float amount) {
        if (!status) {
            System.out.println("Account inactive: Cannot withdraw.");
            return;
        }
        super.withdrawal(amount);
        if (balance < 25.0f) {
            status = false; // Become inactive if below $25
        }
    }

    /**
     * Deposits funds, potentially reactivates if above $25.
     * @param amount Money to deposit
     */
    public void deposit(float amount) {
        super.deposit(amount);
        if (!status && balance >= 25.0f) {
            status = true; // Reactivate account
        }
    }

    /**
     * Applies extra charges for withdrawal over 4, processes monthly update.
     */
    public void monthlyProcess() {
        if (numWithdrawals > 4) {
            serviceCharge += (numWithdrawals - 4); // $1 per excess withdrawal
        }
        super.monthlyProcess();
        if (balance < 25.0f) {
            status = false;
        }
    }

    /**
     * Returns whether account is active.
     * @return true if active, false otherwise
     */
    public boolean isActive() {
        return status;
    }
}
