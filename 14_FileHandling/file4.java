// ---------------- File Information in Java ----------------

/*

Definition:
-----------
The File class provides several methods
to get information about a file.

These methods help us know the file name,
location, permissions, and size.

Important Class:
----------------
File

Important Methods:
------------------
1. getName()
   -> Returns File Name

2. getAbsolutePath()
   -> Returns Complete Path

3. canRead()
   -> Checks Read Permission

4. canWrite()
   -> Checks Write Permission

5. length()
   -> Returns File Size in Bytes

Example:
--------
student.txt

Information:
------------
File Name
File Path
Read Permission
Write Permission
File Size

----------------------------------------------------------
Syntax:
----------------------------------------------------------

File file = new File("student.txt");

file.getName();

file.getAbsolutePath();

file.canRead();

file.canWrite();

file.length();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import File class.
2. Create a File object.
3. Check whether file exists.
4. Get file information.
5. Display file details.
6. End Program.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. File Management Systems
2. Student Record Systems
3. Banking Applications
4. File Monitoring Software
5. Backup and Recovery Systems

*/

import java.io.File;

public class file4 {

    public static void main(String[] args) {

        // Create File Object
        File file = new File("student.txt");

        // Check File Exists
        if(file.exists()) {

            // Display File Name
            System.out.println("File Name : "
                    + file.getName());

            // Display Absolute Path
            System.out.println("File Path : "
                    + file.getAbsolutePath());

            // Check Read Permission
            System.out.println("Readable : "
                    + file.canRead());

            // Check Write Permission
            System.out.println("Writable : "
                    + file.canWrite());

            // Display File Size
            System.out.println("File Size : "
                    + file.length() + " Bytes");
        }
        else {

            System.out.println("File Does Not Exist");
        }

        /*
        Output:

        File Name : student.txt

        File Path : C:\Java\student.txt

        Readable : true

        Writable : true

        File Size : 120 Bytes

        */
    }
}