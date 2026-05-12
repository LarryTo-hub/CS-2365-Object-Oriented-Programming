import java.util.Scanner;

/**
 * WiFiTroubleshooting class guides users through fixing WiFi connection problems.
 * Implements a sequential troubleshooting flowchart.
 */
public class WiFiTroubleshooting {

    // Scanner object for user input
    private Scanner scanner;

    /**
     * Constructor initializes the scanner.
     */
    public WiFiTroubleshooting() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Prompts user with a troubleshooting step and gets their response.
     * @param message The troubleshooting instruction to display
     * @return true if the problem was fixed, false otherwise
     */
    public boolean tryStep(String message) {
        System.out.println(message);
        System.out.print("Did that fix the problem? ");
        // User response to the question
        String response = scanner.nextLine().trim().toLowerCase();
        return response.equals("yes");
    }

    /**
     * Runs the complete troubleshooting sequence.
     */
    public void startTroubleshooting() {
        // Step 1: Reboot the computer
        if (tryStep("Reboot the computer and try to connect.")) {
            return;
        }

        // Step 2: Reboot the router
        if (tryStep("Reboot the router and try to connect.")) {
            return;
        }

        // Step 3: Check cables
        if (tryStep("Make sure the cables between the router & modem are plugged in firmly.")) {
            return;
        }

        // Step 4: Move the router
        if (tryStep("Move the router to a new location and try to connect.")) {
            return;
        }

        // Final step: Get a new router
        System.out.println("Get a new router.");
    }

    /**
     * Closes the scanner resource.
     */
    public void closeScanner() {
        scanner.close();
    }

    public static void main(String[] args) {
        // Create troubleshooting object
        WiFiTroubleshooting troubleshooter = new WiFiTroubleshooting();

        // Run the troubleshooting process
        troubleshooter.startTroubleshooting();

        // Close resources
        troubleshooter.closeScanner();
    }
}
