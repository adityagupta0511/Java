// ---------------- Append Data in File Using FileWriter ----------------

/*

Definition:
-----------
Appending means adding new data
to an existing file without
removing the old data.

In FileWriter, append mode is enabled
by passing true as the second argument
to the constructor.

If append mode is not used,
the old content is overwritten.

Important Class:
----------------
FileWriter

Important Constructor:
----------------------
FileWriter(String fileName, boolean append)

true  -> Append Mode ON

false -> Overwrite Mode

Important Methods:
------------------
1. write()
   -> Writes data into file

2. close()
   -> Closes the writer stream

Example:
--------
Existing File Content:

Hello Java

After Appending:

Hello Java
Welcome to File Handling

----------------------------------------------------------
Syntax:
----------------------------------------------------------

FileWriter writer =
        new FileWriter("student.txt", true);

writer.write("\nNew Data");

writer.close();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import FileWriter class.
2. Create FileWriter object in append mode.
3. Open the file.
4. Write new data.
5. Close the writer.
6. Display success message.
7. Handle IOException.
8. End Program.

Time Complexity:
----------------
O(n)

n = Number of Characters Appended

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Maintain Log Files
2. Add Student Records
3. Update Reports
4. Store Transaction History
5. Save Application Activity

*/

import java.io.FileWriter;
import java.io.IOException;

public class file9 {

    public static void main(String[] args) {

        try {

            // Create FileWriter in Append Mode
            FileWriter writer =
                    new FileWriter("student.txt", true);

            // Append New Data
            writer.write("\nWelcome to File Handling");

            // Close Writer
            writer.close();

            // Success Message
            System.out.println("Data Appended Successfully");

        }
        catch(IOException e) {

            // Display Exception
            System.out.println("Error : " + e);
        }

        /*
        Output (Console):

        Data Appended Successfully

        File Content:

        Hello Java
        Welcome to File Handling

        */
    }
}