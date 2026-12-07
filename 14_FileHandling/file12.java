// ---------------- BufferedWriter in Java ----------------

/*

Definition:
-----------
BufferedWriter is used to write
character data efficiently into a file.

It uses a buffer memory to improve
writing performance.

Instead of writing data directly
to the file every time, data is first
stored in a buffer and then written.

BufferedWriter belongs to the
java.io package.

Advantages:
-----------
1. Faster than FileWriter
2. Efficient for large files
3. Reduces disk access
4. Supports newLine() method

Important Classes:
------------------
BufferedWriter
FileWriter

Important Methods:
------------------
1. write()
   -> Writes data into file

2. newLine()
   -> Inserts a new line

3. close()
   -> Closes the writer stream

Example:
--------
File Content:

Hello Java
Welcome to File Handling

----------------------------------------------------------
Syntax:
----------------------------------------------------------

BufferedWriter bw =
        new BufferedWriter(
                new FileWriter("student.txt"));

bw.write("Hello Java");

bw.newLine();

bw.write("Welcome");

bw.close();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import BufferedWriter and FileWriter.
2. Create FileWriter object.
3. Create BufferedWriter object.
4. Write data using write().
5. Insert new line using newLine().
6. Close BufferedWriter.
7. Handle IOException.
8. End Program.

Time Complexity:
----------------
O(n)

n = Number of Characters Written

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Save Student Records
2. Generate Reports
3. Write Log Files
4. Store User Information
5. Create Configuration Files

*/

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class file12 {

    public static void main(String[] args) {

        try {

            // Create FileWriter Object
            FileWriter fileWriter =
                    new FileWriter("student.txt");

            // Create BufferedWriter Object
            BufferedWriter bw =
                    new BufferedWriter(fileWriter);

            // Write First Line
            bw.write("Hello Java");

            // Insert New Line
            bw.newLine();

            // Write Second Line
            bw.write("Welcome to File Handling");

            // Close BufferedWriter
            bw.close();

            // Success Message
            System.out.println(
                    "Data Written Successfully");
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
        Welcome to File Handling

        */
    }
}