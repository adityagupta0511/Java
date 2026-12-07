// ---------------- FileWriter in Java ----------------

/*

Definition:
-----------
FileWriter is used to write
character data into a file.

If the file does not exist,
Java automatically creates it.

If the file already exists,
its old content is overwritten.

FileWriter belongs to the
java.io package.

Important Class:
----------------
FileWriter

Important Methods:
------------------
1. write()
   -> Writes data into file

2. close()
   -> Closes the writer stream

Example:
--------
student.txt

Data:
-----
Hello Java

----------------------------------------------------------
Syntax:
----------------------------------------------------------

FileWriter writer =
        new FileWriter("student.txt");

writer.write("Hello Java");

writer.close();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import FileWriter class.
2. Create FileWriter object.
3. Open the file.
4. Write data using write().
5. Close the writer using close().
6. Display success message.
7. Handle IOException.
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
1. Save Student Records
2. Store User Data
3. Create Log Files
4. Generate Reports
5. Write Configuration Files

*/

import java.io.FileWriter;
import java.io.IOException;

public class file8 {

    public static void main(String[] args) {

        try {

            // Create FileWriter Object
            FileWriter writer =
                    new FileWriter("student.txt");

            // Write Data into File
            writer.write("Hello Java");

            // Close Writer
            writer.close();

            // Success Message
            System.out.println("Data Written Successfully");

        }
        catch(IOException e) {

            // Display Exception
            System.out.println("Error : " + e);
        }

        /*
        Output (Console):

        Data Written Successfully

        File Content:

        Hello Java

        */
    }
}