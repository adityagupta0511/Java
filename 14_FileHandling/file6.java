// ---------------- Create Folder in Java ----------------

/*

Definition:
-----------
The mkdir() method is used to
create a single folder (directory).

It belongs to the File class.

If the folder is created successfully,
the method returns true.

If the folder already exists or
cannot be created, it returns false.

Important Class:
----------------
File

Important Method:
-----------------
mkdir()

Returns:
----------
true  -> Folder Created Successfully

false -> Folder Already Exists
         or Creation Failed

Example:
--------
JavaFolder

----------------------------------------------------------
Syntax:
----------------------------------------------------------

File folder = new File("JavaFolder");

folder.mkdir();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import File class.
2. Create a File object for folder.
3. Specify folder name.
4. Call mkdir() method.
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
1. Create Project Directories
2. Organize Student Records
3. Store Log Files
4. Manage Backup Folders
5. File Management Systems

*/

import java.io.File;

public class file6 {

    public static void main(String[] args) {

        // Create Folder Object
        File folder = new File("JavaFolder");

        // Create Folder
        if(folder.mkdir()) {

            System.out.println("Folder Created Successfully");
        }
        else {

            System.out.println("Folder Already Exists");
        }

        /*
        Output (If Folder Does Not Exist):

        Folder Created Successfully

        Output (If Folder Already Exists):

        Folder Already Exists

        */
    }
}