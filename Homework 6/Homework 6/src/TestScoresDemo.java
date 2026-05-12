/**
 * TestScoresDemo.java
 * Demonstrates the TestScores class with valid and invalid test scores.
 */
public class TestScoresDemo {
    /**
     * Main method: tests TestScores with various scenarios.
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== TestScores Class Demonstration ===\n");

        // Test 1: Valid scores
        System.out.println("Test 1: Valid Scores");
        try {
            double[] validScores = {85.5, 92.0, 78.5, 95.0, 88.0};
            TestScores test1 = new TestScores(validScores);

            System.out.print("Scores: ");
            for (double score : validScores) {
                System.out.print(score + " ");
            }
            System.out.println("\nAverage: " + test1.getAverage());
            System.out.println("✓ Success!\n");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }

        // Test 2: Negative score
        System.out.println("Test 2: Negative Score (Invalid)");
        try {
            double[] negativeScores = {85.0, -10.0, 90.0, 75.0};
            TestScores test2 = new TestScores(negativeScores);
            System.out.println("Average: " + test2.getAverage());

        } catch (IllegalArgumentException e) {
            System.out.println("✗ Exception caught!");
            System.out.println("Error: " + e.getMessage() + "\n");
        }

        // Test 3: Score greater than 100
        System.out.println("Test 3: Score > 100 (Invalid)");
        try {
            double[] highScores = {95.0, 88.0, 105.0, 92.0};
            TestScores test3 = new TestScores(highScores);
            System.out.println("Average: " + test3.getAverage());

        } catch (IllegalArgumentException e) {
            System.out.println("✗ Exception caught!");
            System.out.println("Error: " + e.getMessage() + "\n");
        }

        // Test 4: All perfect scores
        System.out.println("Test 4: All Perfect Scores");
        try {
            double[] perfectScores = {100.0, 100.0, 100.0, 100.0};
            TestScores test4 = new TestScores(perfectScores);

            System.out.print("Scores: ");
            for (double score : perfectScores) {
                System.out.print(score + " ");
            }
            System.out.println("\nAverage: " + test4.getAverage());
            System.out.println("✓ Success!\n");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }

        // Test 5: Edge case - score exactly 0 and 100
        System.out.println("Test 5: Edge Cases (0 and 100)");
        try {
            double[] edgeScores = {0.0, 50.0, 100.0};
            TestScores test5 = new TestScores(edgeScores);

            System.out.print("Scores: ");
            for (double score : edgeScores) {
                System.out.print(score + " ");
            }
            System.out.println("\nAverage: " + test5.getAverage());
            System.out.println("✓ Success!\n");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }
}
