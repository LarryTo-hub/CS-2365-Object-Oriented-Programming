/**
 * DriverExam class grades the written portion of the driver's license exam.
 * The exam consists of 20 multiple choice questions.
 * A student must correctly answer at least 15 questions to pass.
 */
public class DriverExam {
    // Correct answers for the exam (20 questions)
    private char[] correctAnswers = {'B', 'D', 'A', 'A', 'C', 'A', 'B', 'A', 'C', 'D',
            'B', 'C', 'D', 'A', 'D', 'C', 'C', 'B', 'D', 'A'};

    // Student's answers to the exam
    private char[] givenAnswers;

    // Number of correct answers given by the student
    private int totalCorrect;

    // Boolean array tracking which questions were missed
    private boolean[] missedQuestions;

    /**
     * Constructor that accepts student's answers.
     * @param answers Array of student's answers
     */
    public DriverExam(char[] answers) {
        this.givenAnswers = answers;
        this.missedQuestions = new boolean[20];
        gradeExam();
    }

    /**
     * Grades the exam and updates totalCorrect and missedQuestions fields.
     * This method compares student answers with correct answers.
     */
    private void gradeExam() {
        // Counter for correct answers
        totalCorrect = 0;

        // Compare each answer
        for (int i = 0; i < correctAnswers.length; i++) {
            if (givenAnswers[i] == correctAnswers[i]) {
                totalCorrect++;
                missedQuestions[i] = false;
            } else {
                missedQuestions[i] = true;
            }
        }
    }

    /**
     * Determines if the student passed the exam.
     * @return true if student answered at least 15 questions correctly, false otherwise
     */
    public boolean passed() {
        return totalCorrect >= 15;
    }

    /**
     * Returns the total number of correctly answered questions.
     * @return Number of correct answers
     */
    public int totalCorrect() {
        return totalCorrect;
    }

    /**
     * Returns the total number of incorrectly answered questions.
     * @return Number of incorrect answers
     */
    public int totalIncorrect() {
        return 20 - totalCorrect;
    }

    /**
     * Returns an array of question numbers that were missed.
     * Uses the missedQuestions boolean array to determine which questions were incorrect.
     * @return Array of integers representing question numbers (1-based indexing)
     */
    public int[] questionsMissed() {
        // Count how many questions were missed
        int missedCount = totalIncorrect();

        // Create array to hold missed question numbers
        int[] missed = new int[missedCount];

        // Index for missed array
        int index = 0;

        // Find all missed questions
        for (int i = 0; i < missedQuestions.length; i++) {
            if (missedQuestions[i]) {
                // Add 1 to convert from 0-based to 1-based indexing
                missed[index] = i + 1;
                index++;
            }
        }

        return missed;
    }
}
