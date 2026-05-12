/**
 * TestScores.java
 * Class that validates and calculates the average of test scores.
 * Throws IllegalArgumentException for invalid scores.
 */
public class TestScores {
    // Array to store test scores
    private double[] scores;

    /**
     * Constructor: accepts array of test scores and validates them.
     * @param scores Array of test scores
     * @throws IllegalArgumentException if any score is negative or > 100
     */
    public TestScores(double[] scores) {
        // Validate each score in the array
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] < 0 || scores[i] > 100) {
                throw new IllegalArgumentException(
                        "Invalid score at index " + i + ": " + scores[i] +
                                ". Scores must be between 0 and 100."
                );
            }
        }
        // If all scores are valid, store the array
        this.scores = scores;
    }

    /**
     * Calculates and returns the average of all test scores.
     * @return Average score
     */
    public double getAverage() {
        // Sum to accumulate all scores
        double sum = 0.0;

        // Add each score to sum
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }

        // Calculate and return average
        return sum / scores.length;
    }

    /**
     * Gets the array of test scores.
     * @return Array of scores
     */
    public double[] getScores() {
        return scores;
    }
}
