// ---------------- Create File in Java ----------------

/*

Definition:
-----------
The File class is used to create
and manage files in Java.

A file can be created using the
createNewFile() method.

If the file already exists,
a new file is not created.

Important Class:
----------------
File

Important Method:
-----------------
createNewFile()

Returns:
----------
true  -> File Created Successfully

false -> File Already Exists

Example:
--------
student.txt

----------------------------------------------------------
Syntax:
----------------------------------------------------------

File file = new File("student.txt");

file.createNewFile();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import File and IOException classes.
2. Create a File object.
3. Call createNewFile() method.
4. Check returned value.
5. Display appropriate message.
6. Handle IOException.
7. End Program.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Create Student Records
2. Create Log Files
3. Create Backup Files
4. Create Configuration Files
5. Create Report Files

*/

import java.io.File;
import java.io.IOException;

public class file2 {

    public static void main(String[] args) {

        try {

            // Create File Object
            File file = new File("student.txt");

            // Create New File
            if(file.createNewFile()) {

                System.out.println("File Created Successfully");
            }
            else {

                System.out.println("File Already Exists");
            }

        }
        catch(IOException e) {

            // Display Exception Message
            System.out.println("Error : " + e);
        }

        /*
        Output (If File Does Not Exist):

        File Created Successfully

        Output (If File Already Exists):

        File Already Exists

        */
    }
}