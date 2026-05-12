package LarryTo;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteStudentsBinary {
    public static void main(String[] args) {
        // Create an array of at least four student names
        String[] students = { "Alice", "Bob", "Charlie", "Diana" };

        DataOutputStream dos = null;
        FileOutputStream fos = null;

        try {
            // Create a binary file named StudentsData.dat
            // Use FileOutputStream and DataOutputStream
            fos = new FileOutputStream("StudentsData.dat");
            dos = new DataOutputStream(fos);

            // Write each student name to the binary file
            for (String name : students) {
                // writeUTF writes the String in a binary format with length information
                dos.writeUTF(name);
            }

            System.out.println("Student names written to StudentsData.dat successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        } finally {
            // Close all output streams properly
            try {
                if (dos != null) {
                    dos.close();  // This also closes the underlying FileOutputStream
                } else if (fos != null) {
                    // Fallback: close fos if dos was never created
                    fos.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing file: " + e.getMessage());
            }
        }
    }
}
