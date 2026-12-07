// ---------------- PrintWriter in Java ----------------

/*

Definition:
-----------
PrintWriter is used to write
formatted text data into a file.

It provides convenient methods like
print(), println(), and printf().

PrintWriter is easier to use than
FileWriter for writing formatted output.

PrintWriter belongs to the
java.io package.

Advantages:
-----------
1. Supports print()
2. Supports println()
3. Supports printf()
4. Easy formatted writing
5. Suitable for reports and logs

Important Class:
----------------
PrintWriter

Important Methods:
------------------
1. print()
   -> Writes data without new line

2. println()
   -> Writes data with new line

3. printf()
   -> Writes formatted data

4. close()
   -> Closes the writer stream

Example:
--------
File Content:

Name : Aditya
Course : Java
Marks : 95

----------------------------------------------------------
Syntax:
----------------------------------------------------------

PrintWriter pw =
        new PrintWriter("student.txt");

pw.println("Hello Java");

pw.close();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import PrintWriter class.
2. Create PrintWriter object.
3. Open the file.
4. Write formatted data.
5. Close the writer.
6. Display success message.
7. Handle exceptions.
8. End Program.

Time Complexity:
----------------
O(n)

n = Number of Characters Written

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Generate Student Reports
2. Create Log Files
3. Save Employee Records
4. Produce Billing Reports
5. Generate Formatted Documents

*/

import java.io.PrintWriter;
import java.io.IOException;

public class file13 {

    public static void main(String[] args) {

        try {

            // Create PrintWriter Object
            PrintWriter pw =
                    new PrintWriter("student.txt");

            // Write Student Details
            pw.println("Name : Aditya");
            pw.println("Course : Java");
            pw.println("Marks : 95");

            // Close PrintWriter
            pw.close();

            // Success Message
            System.out.println(
                    "Formatted Data Written Successfully");

        }
        catch(IOException e) {

            // Display Exception
            System.out.println("Error : " + e);
        }

        /*
        Output (Console):

        Formatted Data Written Successfully

        File Content:

        Name : Aditya
        Course : Java
        Marks : 95

        */
    }
}