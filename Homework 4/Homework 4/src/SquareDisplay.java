/**
 * This class displays a square pattern using the character 'X'.
 * The user enters a positive integer no greater than 15, which determines
 * the size of the square.
 */

import java.util.Scanner;

public class SquareDisplay {
    public static void main(String[] args) {
        // Scanner object for reading user input
        Scanner input = new Scanner(System.in);

        // Variable to store the square size
        int size;

        // Prompt user for input
        System.out.print("Enter a positive integer no greater than 15: ");
        size = input.nextInt();

        // Validate input
        if(size <= 0 || size > 15) {
            System.out.println("Invalid input. Please enter a number between 1 and 15.");
            input.close();
            return;
        }

        // Outer loop for rows
        for(int i = 0; i < size; i++) {
            // Inner loop for columns
            for(int j = 0; j < size; j++) {
                // Print 'X' without newline
                System.out.print("X");
            }
            // Move to next line after each row
            System.out.println();
        }

        // Close scanner
        input.close();
    }
}
