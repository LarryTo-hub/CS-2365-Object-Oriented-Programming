import java.util.Scanner;

/**
 * RomanNumerals class converts integers to Roman numeral representation.
 * Accepts input between 1 and 90 inclusive.
 */
public class RomanNumerals {

    /**
     * Converts an integer to its Roman numeral equivalent.
     * @param num The number to convert (must be between 1 and 90)
     * @return String representation of the Roman numeral
     */
    public static String convertToRoman(int num) {
        // Array of Roman numeral values
        String[] romanSymbols = {"XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        // Array of corresponding integer values
        int[] values = {90, 50, 40, 10, 9, 5, 4, 1};

        // Result string to build the Roman numeral
        String result = "";

        // Loop through each value and build the Roman numeral
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                result += romanSymbols[i];
                num -= values[i];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        // Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        // Variable to store user input
        int number;

        // Loop until valid input is received
        do {
            System.out.print("Enter a number between 1 and 90 inclusive: ");
            number = scanner.nextInt();

            // Check if number is out of range
            if (number < 1 || number > 90) {
                System.out.println("Invalid input. Please enter a number between 1 and 90.");
            }
        } while (number < 1 || number > 90);

        // Convert and display the result
        String romanNumeral = convertToRoman(number);
        System.out.println("\nRoman Numeral of " + number + ": " + romanNumeral);

        scanner.close();
    }
}
