// ---------------- BufferedReader in Java ----------------

/*

Definition:
-----------
BufferedReader is used to read
character data efficiently from a file.

It uses a buffer memory to improve
reading performance.

Unlike FileReader, BufferedReader
can read an entire line at once.

BufferedReader belongs to the
java.io package.

Advantages:
-----------
1. Faster than FileReader
2. Reads complete lines
3. Efficient for large files
4. Reduces disk access

Important Classes:
------------------
BufferedReader
FileReader

Important Methods:
------------------
1. readLine()
   -> Reads one complete line

2. close()
   -> Closes the reader stream

Return Value of readLine():
---------------------------
String -> Line Found

null -> End of File (EOF)

Example:
--------
File Content:

Hello Java
Welcome to File Handling

Output:

Hello Java
Welcome to File Handling

----------------------------------------------------------
Syntax:
----------------------------------------------------------

BufferedReader br =
        new BufferedReader(
                new FileReader("student.txt"));

String line;

while((line = br.readLine()) != null) {

    System.out.println(line);
}

br.close();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import BufferedReader and FileReader.
2. Create FileReader object.
3. Create BufferedReader object.
4. Read file line by line.
5. Check for end of file (null).
6. Display each line.
7. Close BufferedReader.
8. Handle IOException.
9. End Program.

Time Complexity:
----------------
O(n)

n = Number of Characters in File

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Read Student Records
2. Read Large Text Files
3. Read Log Files
4. Read Configuration Files
5. Read Reports and Documents

*/

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class file11 {

    public static void main(String[] args) {

        try {

            // Create FileReader Object
            FileReader fileReader =
                    new FileReader("student.txt");

            // Create BufferedReader Object
            BufferedReader br =
                    new BufferedReader(fileReader);

            // Variable to Store Each Line
            String line;

            // Read File Line by Line
            while((line = br.readLine()) != null) {

                // Display Current Line
                System.out.println(line);
            }

            // Close BufferedReader
            br.close();

        }
        catch(IOException e) {

            // Display Exception
            System.out.println("Error : " + e);
        }

        /*
        Example File Content:

        Hello Java
        Welcome to File Handling

        Output:

        Hello Java
        Welcome to File Handling

        */
    }
}