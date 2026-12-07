// ---------------- FileReader in Java ----------------

/*

Definition:
-----------
FileReader is used to read
character data from a file.

It reads one character at a time.

FileReader belongs to the
java.io package.

If the file does not exist,
FileNotFoundException occurs.

Important Class:
----------------
FileReader

Important Methods:
------------------
1. read()
   -> Reads one character

2. close()
   -> Closes the reader stream

Return Value of read():
-----------------------
Character Value -> Data Found

-1 -> End of File (EOF)

Example:
--------
File Content:

Hello Java

Output:

Hello Java

----------------------------------------------------------
Syntax:
----------------------------------------------------------

FileReader reader =
        new FileReader("student.txt");

int data;

while((data = reader.read()) != -1) {

    System.out.print((char)data);
}

reader.close();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import FileReader class.
2. Create FileReader object.
3. Open the file.
4. Read one character at a time.
5. Check for end of file (-1).
6. Display characters.
7. Close the reader.
8. Handle IOException.
9. End Program.

Time Complexity:
----------------
O(n)

n = Number of Characters in File

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Read Student Records
2. Read Configuration Files
3. Read Log Files
4. Read Text Reports
5. Read User Data

*/

import java.io.FileReader;
import java.io.IOException;

public class file10 {

    public static void main(String[] args) {

        try {

            // Create FileReader Object
            FileReader reader =
                    new FileReader("student.txt");

            // Variable to Store Character
            int data;

            // Read File Character by Character
            while((data = reader.read()) != -1) {

                // Display Character
                System.out.print((char)data);
            }

            // Close Reader
            reader.close();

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