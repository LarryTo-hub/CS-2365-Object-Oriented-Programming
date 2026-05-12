import java.util.Scanner;

/**
 * Demonstration program for the ChargeAccountValidator class.
 * Prompts user to enter charge account numbers and validates them.
 */
public class ChargeAccountDemo {
    public static void main(String[] args) {
        // Scanner for user input
        Scanner input = new Scanner(System.in);

        // Create validator object
        ChargeAccountValidator validator = new ChargeAccountValidator();

        // Variable to store user's choice to continue
        String choice;

        do {
            System.out.print("Enter a charge account number: ");

            // Variable to store the account number entered
            int accountNumber = 0;

            // Boolean flag for valid input
            boolean validInput = false;

            // Input validation loop
            while (!validInput) {
                try {
                    accountNumber = input.nextInt();
                    validInput = true;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter a numeric account number.");
                    System.out.print("Enter a charge account number: ");
                    input.nextLine(); // Clear the buffer
                }
            }

            // Validate the account number
            if (validator.isValid(accountNumber)) {
                System.out.println("Valid, the charge account number exists.");
            } else {
                System.out.println("Invalid, the charge account number does not exist.");
            }

            // Ask if user wants to continue
            System.out.print("\nDo you want to check another account? (yes/no): ");
            input.nextLine(); // Clear the buffer
            choice = input.nextLine().toLowerCase();
            System.out.println();

        } while (choice.equals("yes") || choice.equals("y"));

        System.out.println("Thank you for using the Charge Account Validator.");

        // Close scanner
        input.close();
    }
}
