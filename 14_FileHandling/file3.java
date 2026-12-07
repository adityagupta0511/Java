// ---------------- Check File Exists in Java ----------------

/*

Definition:
-----------
The exists() method is used to check
whether a file or folder exists or not.

It belongs to the File class.

If the specified file is available,
the method returns true.

If the file is not available,
the method returns false.

Important Class:
----------------
File

Important Method:
-----------------
exists()

Returns:
----------
true  -> File Exists

false -> File Does Not Exist

Example:
--------
student.txt

----------------------------------------------------------
Syntax:
----------------------------------------------------------

File file = new File("student.txt");

file.exists();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import File class.
2. Create a File object.
3. Specify the file name.
4. Call exists() method.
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
1. Check File Availability
2. Validate File Before Reading
3. Prevent File Not Found Errors
4. Verify Backup Files
5. Check Configuration Files

*/

import java.io.File;

public class file3 {

    public static void main(String[] args) {

        // Create File Object
        File file = new File("student.txt");

        // Check Whether File Exists
        if(file.exists()) {

            System.out.println("File Exists");
        }
        else {

            System.out.println("File Does Not Exist");
        }

        /*
        Output (If File Exists):

        File Exists

        Output (If File Does Not Exist):

        File Does Not Exist

        */
    }
}