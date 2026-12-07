// ---------------- Delete File in Java ----------------

/*

Definition:
-----------
The delete() method is used to
delete an existing file.

It belongs to the File class.

If the file is successfully deleted,
the method returns true.

If the file does not exist or cannot
be deleted, the method returns false.

Important Class:
----------------
File

Important Method:
-----------------
delete()

Returns:
----------
true  -> File Deleted Successfully

false -> File Deletion Failed

Example:
--------
student.txt

----------------------------------------------------------
Syntax:
----------------------------------------------------------

File file = new File("student.txt");

file.delete();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import File class.
2. Create a File object.
3. Specify the file name.
4. Call delete() method.
5. Check returned value.
6. Display appropriate message.
7. End Program.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Remove Unwanted Files
2. Delete Temporary Files
3. Delete Backup Files
4. Manage Storage Space
5. File Management Systems

*/

import java.io.File;

public class file5 {

    public static void main(String[] args) {

        // Create File Object
        File file = new File("student.txt");

        // Delete File
        if(file.delete()) {

            System.out.println("File Deleted Successfully");
        }
        else {

            System.out.println("File Deletion Failed");
        }

        /*
        Output (If File Exists):

        File Deleted Successfully

        Output (If File Does Not Exist):

        File Deletion Failed

        */
    }
}