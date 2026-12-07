// ---------------- List Files and Folders in Java ----------------

/*

Definition:
-----------
The list() method is used to
display all files and folders
present inside a directory.

It belongs to the File class.

The method returns an array
of String containing the names
of files and folders.

Important Class:
----------------
File

Important Method:
-----------------
list()

Return Type:
------------
String[]

Returns:
----------
Names of Files and Folders

null -> If Directory Does Not Exist

Example:
--------
Directory:

JavaProject/

    student.txt
    employee.txt
    Images/
    Documents/

Output:

student.txt
employee.txt
Images
Documents

----------------------------------------------------------
Syntax:
----------------------------------------------------------

File folder = new File(".");

String[] files = folder.list();

for(String file : files) {

    System.out.println(file);
}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import File class.
2. Create a File object for directory.
3. Call list() method.
4. Store result in String array.
5. Traverse array using loop.
6. Display file/folder names.
7. End Program.

Time Complexity:
----------------
O(n)

n = Number of Files and Folders

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. File Explorer Applications
2. Folder Management Systems
3. Backup Software
4. Document Management Systems
5. Directory Monitoring Tools

*/

import java.io.File;

public class file16 {

    public static void main(String[] args) {

        // Current Directory
        File folder = new File(".");

        // Get File and Folder Names
        String[] items = folder.list();

        // Check Directory Exists
        if(items != null) {

            System.out.println(
                    "Files and Folders:");

            // Display All Items
            for(String item : items) {

                System.out.println(item);
            }
        }
        else {

            System.out.println(
                    "Directory Not Found");
        }

        /*
        Example Output:

        Files and Folders:

        student.txt
        employee.txt
        Images
        Documents

        */
    }
}