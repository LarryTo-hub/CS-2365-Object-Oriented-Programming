/* Write a demo program that:
1. If instantiates a BankAccount object
2. Attempts to withdraw -50 (negative fifty)
    should throw an exception
3. Then attempts to withdraw 100
    should also throw an exception

 Exceptions may be handled by try-catch block and/or throws clause Print appropriate error messages for
 each failed withdrawal.
 */
package LarryTo;

public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // 2. Attempt to withdraw -50 (negative fifty) - should throw IllegalArgumentException
        try {
            System.out.println("Attempting to withdraw -50");
            account.withdraw(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 3. Attempt to withdraw 100 - should throw InsufficientFundsException
        try {
            System.out.println("Attempting to withdraw 100");
            account.withdraw(100);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}