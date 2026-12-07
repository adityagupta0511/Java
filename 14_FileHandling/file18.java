// ---------------- Copy File in Java ----------------

/*

Definition:
-----------
Copying a file means creating
an exact duplicate of an existing file.

Using FileInputStream and
FileOutputStream, we can copy
data from one file to another.

The source file remains unchanged,
and a new destination file is created.

Important Classes:
------------------
1. FileInputStream
2. FileOutputStream

Important Methods:
------------------
1. read()
   -> Reads data from source file

2. write()
   -> Writes data into destination file

3. close()
   -> Closes the stream

Example:
--------
Source File:

student.txt

Content:

Hello Java
Welcome to File Handling

Destination File:

copy.txt

Content:

Hello Java
Welcome to File Handling

----------------------------------------------------------
Syntax:
----------------------------------------------------------

FileInputStream fis =
        new FileInputStream("student.txt");

FileOutputStream fos =
        new FileOutputStream("copy.txt");

int data;

while((data = fis.read()) != -1) {

    fos.write(data);
}

fis.close();
fos.close();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import FileInputStream class.
2. Import FileOutputStream class.
3. Open source file.
4. Create destination file.
5. Read data byte by byte.
6. Write data into destination file.
7. Repeat until end of file.
8. Close both streams.
9. Display success message.
10. Handle IOException.
11. End Program.

Time Complexity:
----------------
O(n)

n = Number of Bytes in File

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. File Backup Systems
2. Data Migration
3. Document Management Systems
4. File Sharing Applications
5. Database Export Utilities
6. Cloud Storage Applications

*/

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class file18 {

    public static void main(String[] args) {

        try {

            // Open Source File
            FileInputStream fis =
                    new FileInputStream("student.txt");

            // Create Destination File
            FileOutputStream fos =
                    new FileOutputStream("copy.txt");

            // Variable to Store Byte Data
            int data;

            // Copy File Byte by Byte
            while((data = fis.read()) != -1) {

                fos.write(data);
            }

            // Close Input Stream
            fis.close();

            // Close Output Stream
            fos.close();

            // Success Message
            System.out.println(
                    "File Copied Successfully");
        }
        catch(IOException e) {

            // Display Exception
            System.out.println("Error : " + e);
        }

        /*
        Source File:

        student.txt

        Content:

        Hello Java
        Welcome to File Handling


        Destination File:

        copy.txt

        Content:

        Hello Java
        Welcome to File Handling


        Output (Console):

        File Copied Successfully

        */
    }
}