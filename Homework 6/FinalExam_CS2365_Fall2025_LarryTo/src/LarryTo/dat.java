package LarryTo;

/* Write a Java Program that:
1. Creates a binary file named StudentsData.dat
2. Uses FileOutputStream and/or DataOutputStream.
3. Creates an array of atleast four student names (any nameas).
4. Writes each student name to the binary file
5. Closes all output streams properly
 */

package LarryTo.StudentsData;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteStudentsBinary {
    public static void main(String[] args) {
        // 3. Create an array of at least four student names
        String[] students = { "Alice", "Bob", "Charlie", "Diana" };

        DataOutputStream dos = null;
        FileOutputStream fos = null;

        try {
            // 1. Create a binary file named StudentsData.dat
            // 2. Use FileOutputStream and DataOutputStream
            fos = new FileOutputStream("StudentsData.dat");
            dos = new DataOutputStream(fos);

            // 4. Write each student name to the binary file
            for (String name : students) {
                // writeUTF writes the String in a binary format with length information
                dos.writeUTF(name);
            }

            System.out.println("Student names written to StudentsData.dat successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        } finally {
            // 5. Close all output streams properly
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

