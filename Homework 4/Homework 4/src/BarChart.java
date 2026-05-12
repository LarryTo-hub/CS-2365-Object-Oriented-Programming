/**
 * This class displays a bar chart showing sales data for five stores.
 * Each asterisk represents $100 in sales.
 */

import java.util.Scanner;

public class BarChart {
    public static void main(String[] args) {
        // Scanner object for reading user input
        Scanner input = new Scanner(System.in);

        // Array to store sales for 5 stores
        int[] sales = new int[5];

        // Loop to get sales data from user
        for(int i = 0; i < 5; i++) {
            System.out.print("Enter today's sales for store " + (i + 1) + ": ");
            sales[i] = input.nextInt();
        }

        // Display the bar chart header
        System.out.println("\nSALES BAR CHART");

        // Loop through each store to display bar chart
        for(int i = 0; i < 5; i++) {
            // Display store label
            System.out.print("Store " + (i + 1) + ": ");

            // Calculate number of asterisks (each represents $100)
            int asterisks = sales[i] / 100;

            // Inner loop to print asterisks
            for(int j = 0; j < asterisks; j++) {
                System.out.print("*");
            }

            // Move to next line after each store
            System.out.println();
        }

        // Close scanner
        input.close();
    }
}
