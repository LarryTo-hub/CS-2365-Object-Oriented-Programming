/**
 * ChargeAccountValidator class validates charge account numbers
 * by checking them against a list of valid account numbers.
 * Uses linear search algorithm to find matching account numbers.
 */
public class ChargeAccountValidator {
    // Array of valid charge account numbers
    private int[] validAccounts = {5658845, 4520125, 7895122, 8777541,
            8451277, 1302850, 8080152, 4562555,
            5552012, 5050552, 7825877, 1250255,
            1005231, 6545231, 3852085, 7576651,
            7881200, 4581002};

    /**
     * Validates a charge account number using linear search.
     * Searches through the validAccounts array sequentially to find a match.
     * @param accountNumber The charge account number to validate
     * @return true if the account number is valid, false otherwise
     */
    public boolean isValid(int accountNumber) {
        // Boolean flag to track if account is found
        boolean found = false;

        // Index counter for linear search
        int index = 0;

        // Perform linear search through the array
        while (!found && index < validAccounts.length) {
            if (validAccounts[index] == accountNumber) {
                // Account number found
                found = true;
            }
            index++;
        }

        return found;
    }

    /**
     * Alternative implementation using a for loop for linear search.
     * Searches through the validAccounts array to find a match.
     * @param accountNumber The charge account number to validate
     * @return true if the account number is valid, false otherwise
     */
    public boolean isValidAlt(int accountNumber) {
        // Perform linear search using for loop
        for (int i = 0; i < validAccounts.length; i++) {
            if (validAccounts[i] == accountNumber) {
                return true;
            }
        }

        // Account number not found
        return false;
    }
}
