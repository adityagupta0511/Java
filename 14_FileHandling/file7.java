// ---------------- Create Multiple Folders in Java ----------------

/*

Definition:
-----------
The mkdirs() method is used to
create multiple folders (directories)
at the same time.

If parent folders do not exist,
Java automatically creates them.

It belongs to the File class.

Important Class:
----------------
File

Important Method:
-----------------
mkdirs()

Returns:
----------
true  -> Directories Created Successfully

false -> Directories Already Exist
         or Creation Failed

Example:
--------
A/B/C

Here:
A -> Parent Folder

B -> Child Folder

C -> Sub Child Folder

----------------------------------------------------------
Syntax:
----------------------------------------------------------

File folder = new File("A/B/C");

folder.mkdirs();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import File class.
2. Create a File object.
3. Specify nested folder path.
4. Call mkdirs() method.
5. Check returned value.
6. Display appropriate message.
7. End Program.

Time Complexity:
----------------
O(n)

n = Number of Directories

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Create Project Structure
2. Create Backup Directories
3. Organize Student Records
4. Manage Log File Folders
5. Enterprise Applications

*/

import java.io.File;

public class file7 {

    public static void main(String[] args) {

        // Create Directory Path
        File folder = new File("A/B/C");

        // Create Multiple Directories
        if(folder.mkdirs()) {

            System.out.println("Directories Created Successfully");
        }
        else {

            System.out.println("Directories Already Exist");
        }

        /*
        Output (If Directories Do Not Exist):

        Directories Created Successfully

        Output (If Directories Already Exist):

        Directories Already Exist

        */
    }
}