import java.util.Scanner;

/**
 * Demonstration program for the DriverExam class.
 * Prompts user to enter student answers and displays exam results.
 */
public class DriverExamDemo {
    public static void main(String[] args) {
        // Scanner for user input
        Scanner input = new Scanner(System.in);

        // Array to store student's 20 answers
        char[] studentAnswers = new char[20];

        System.out.println("Enter the student's answers for the 20-question exam:");
        System.out.println("Valid answers are: A, B, C, or D\n");

        // Collect answers for all 20 questions
        for (int i = 0; i < 20; i++) {
            boolean validInput = false;

            // Keep asking until valid input is received
            while (!validInput) {
                System.out.print("Question " + (i + 1) + " Student Answer: ");
                String answer = input.nextLine().toUpperCase();

                // Input validation - only accept A, B, C, or D
                if (answer.length() == 1 &&
                        (answer.charAt(0) == 'A' || answer.charAt(0) == 'B' ||
                                answer.charAt(0) == 'C' || answer.charAt(0) == 'D')) {
                    studentAnswers[i] = answer.charAt(0);
                    validInput = true;
                } else {
                    System.out.println("Invalid input! Please enter A, B, C, or D.");
                }
            }
        }

        // Create DriverExam object with student's answers
        DriverExam exam = new DriverExam(studentAnswers);

        // Display results
        System.out.println("\n===== EXAM RESULTS =====");
        System.out.println("Passed: " + exam.passed());
        System.out.println("Total Correct: " + exam.totalCorrect());
        System.out.println("Total Incorrect: " + exam.totalIncorrect());

        // Display missed question numbers
        int[] missed = exam.questionsMissed();
        if (missed.length > 0) {
            System.out.print("Question Numbers Missed: ");
            for (int i = 0; i < missed.length; i++) {
                System.out.print(missed[i]);
                if (i < missed.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        } else {
            System.out.println("Question Numbers Missed: None - Perfect Score!");
        }

        // Close scanner
        input.close();
    }
}
