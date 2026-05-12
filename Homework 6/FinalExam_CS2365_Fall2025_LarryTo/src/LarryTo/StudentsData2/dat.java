/* Write a second java program that:
1. Opens the same file: StudentsData.dat
2. Uses FileInputStream and/or DataInputStream
3. Reads and prints all the student names written in part 1
4. Closes all output streams properly
Restrictions:
Use only standard java i/o classes
do not use scanner or buffered reader
\handle all necessary exceptions (IOexception, EOFException,etc)
 */
package LarryTo.StudentsData2;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

public class ReadStudentsBinary {
    public static void main(String[] args) {
        FileInputStream fis = null;
        DataInputStream dis = null;

        try {
            // 1. Open the same file: StudentsData.dat
            fis = new FileInputStream("StudentsData.dat");
            // 2. Use FileInputStream and DataInputStream
            dis = new DataInputStream(fis);

            System.out.println("Student names in StudentsData.dat:");

            // 3. Read and print all the student names
            while (true) {
                try {
                    String name = dis.readUTF(); // Reads each name written with writeUTF
                    System.out.println(name);
                } catch (EOFException eof) {
                    // End of file reached; break out of the loop
                    break;
                }
            }
        } catch (IOException e) {
            // Handle IOExceptions (including file not found, etc.)
            System.out.println("I/O error: " + e.getMessage());
        } finally {
            // 4. Close all input streams properly
            try {
                if (dis != null) {
                    dis.close();  // This also closes the underlying FileInputStream
                } else if (fis != null) {
                    fis.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing file: " + e.getMessage());
            }
        }
    }
}
