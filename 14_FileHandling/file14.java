// ---------------- FileInputStream in Java ----------------

/*

Definition:
-----------
FileInputStream is used to read
binary data from a file.

It reads data byte by byte.

FileInputStream is mainly used for:

1. Images
2. PDF Files
3. Audio Files
4. Video Files
5. Binary Files

Although it can read text files,
FileReader is preferred for text data.

FileInputStream belongs to the
java.io package.

Important Class:
----------------
FileInputStream

Important Methods:
------------------
1. read()
   -> Reads one byte at a time

2. close()
   -> Closes the input stream

Return Value of read():
-----------------------
Byte Value -> Data Found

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

FileInputStream fis =
        new FileInputStream("student.txt");

int data;

while((data = fis.read()) != -1) {

    System.out.print((char)data);
}

fis.close();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import FileInputStream class.
2. Create FileInputStream object.
3. Open the file.
4. Read data byte by byte.
5. Check for end of file (-1).
6. Display data.
7. Close the stream.
8. Handle IOException.
9. End Program.

Time Complexity:
----------------
O(n)

n = Number of Bytes in File

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Read Image Files
2. Read PDF Documents
3. Read Audio Files
4. Read Video Files
5. Read Binary Data Files

*/

import java.io.FileInputStream;
import java.io.IOException;

public class file14 {

    public static void main(String[] args) {

        try {

            // Create FileInputStream Object
            FileInputStream fis =
                    new FileInputStream("student.txt");

            // Variable to Store Byte Data
            int data;

            // Read File Byte by Byte
            while((data = fis.read()) != -1) {

                // Display Byte as Character
                System.out.print((char)data);
            }

            // Close Input Stream
            fis.close();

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