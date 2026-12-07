// ---------------- Rename File in Java ----------------

/*

Definition:
-----------
The renameTo() method is used
to rename an existing file.

It belongs to the File class.

A new File object is created
with the new file name.

If the renaming operation is
successful, the method returns true.

Otherwise, it returns false.

Important Class:
----------------
File

Important Method:
-----------------
renameTo()

Returns:
----------
true  -> File Renamed Successfully

false -> Rename Failed

Example:
--------
Old File Name:

student.txt

New File Name:

studentData.txt

----------------------------------------------------------
Syntax:
----------------------------------------------------------

File oldFile =
        new File("student.txt");

File newFile =
        new File("studentData.txt");

oldFile.renameTo(newFile);

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import File class.
2. Create File object for old file.
3. Create File object for new file.
4. Call renameTo() method.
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
1. Rename Student Records
2. Rename Log Files
3. Rename Backup Files
4. File Management Systems
5. Document Management Applications

*/

import java.io.File;

public class file17 {

    public static void main(String[] args) {

        // Old File Object
        File oldFile =
                new File("student.txt");

        // New File Object
        File newFile =
                new File("studentData.txt");

        // Check File Exists
        if(oldFile.exists()) {

            // Rename File
            if(oldFile.renameTo(newFile)) {

                System.out.println(
                        "File Renamed Successfully");
            }
            else {

                System.out.println(
                        "Rename Operation Failed");
            }
        }
        else {

            System.out.println(
                    "Source File Does Not Exist");
        }

        /*
        Output (Success):

        File Renamed Successfully

        Before:

        student.txt

        After:

        studentData.txt


        Output (Failure):

        Source File Does Not Exist

        */
    }
}