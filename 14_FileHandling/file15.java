// ---------------- FileOutputStream in Java ----------------

/*

Definition:
-----------
FileOutputStream is used to write
binary data into a file.

It writes data byte by byte.

FileOutputStream is mainly used for:

1. Images
2. PDF Files
3. Audio Files
4. Video Files
5. Binary Files

Although it can write text files,
FileWriter is preferred for text data.

FileOutputStream belongs to the
java.io package.

Important Class:
----------------
FileOutputStream

Important Methods:
------------------
1. write()
   -> Writes byte data into file

2. close()
   -> Closes the output stream

Example:
--------
Data:

Hello Java

File Content After Writing:

Hello Java

----------------------------------------------------------
Syntax:
----------------------------------------------------------

FileOutputStream fos =
        new FileOutputStream("student.txt");

String data = "Hello Java";

fos.write(data.getBytes());

fos.close();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import FileOutputStream class.
2. Create FileOutputStream object.
3. Open the file.
4. Convert data into bytes.
5. Write bytes into file.
6. Close the stream.
7. Display success message.
8. Handle IOException.
9. End Program.

Time Complexity:
----------------
O(n)

n = Number of Bytes Written

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Save Images
2. Create PDF Files
3. Store Audio Files
4. Store Video Files
5. Write Binary Data
6. Backup Systems
7. File Transfer Applications

*/

import java.io.FileOutputStream;
import java.io.IOException;

public class file15 {

    public static void main(String[] args) {

        try {

            // Create FileOutputStream Object
            FileOutputStream fos =
                    new FileOutputStream("student.txt");

            // Data to Write
            String data =
                    "Hello Java\nWelcome to File Handling";

            // Convert String into Bytes
            byte[] byteData =
                    data.getBytes();

            // Write Bytes into File
            fos.write(byteData);

            // Close Output Stream
            fos.close();

            // Success Message
            System.out.println(
                    "Binary Data Written Successfully");

        }
        catch(IOException e) {

            // Display Exception
            System.out.println("Error : " + e);
        }

        /*
        Output (Console):

        Binary Data Written Successfully

        File Content:

        Hello Java
        Welcome to File Handling

        */
    }
}