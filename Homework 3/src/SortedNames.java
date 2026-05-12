import java.util.Scanner;
import java.util.Arrays;

/**
 * SortedNames class accepts three names and displays them in alphabetical order.
 */
public class SortedNames {

    /**
     * Sorts an array of names in ascending alphabetical order.
     * @param names Array of three names to sort
     */
    public static void sortNames(String[] names) {
        Arrays.sort(names);
    }

    /**
     * Displays the sorted names with numbered formatting.
     * @param names Array of sorted names to display
     */
    public static void displaySortedNames(String[] names) {
        System.out.println("Names Sorted in Ascending Order:");
        for (int i = 0; i < names.length; i++) {
            // Counter for numbering the names
            System.out.println((i + 1) + ". " + names[i]);
        }
    }

    public static void main(String[] args) {
        // Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        // Array to store the three names
        String[] names = new String[3];

        // Prompt and read first name
        System.out.print("Enter the first name: ");
        names[0] = scanner.nextLine();

        // Prompt and read second name
        System.out.print("Enter the second name: ");
        names[1] = scanner.nextLine();

        // Prompt and read third name
        System.out.print("Enter the third name: ");
        names[2] = scanner.nextLine();

        // Sort the names
        sortNames(names);

        // Display the sorted names
        displaySortedNames(names);

        scanner.close();
    }
}
