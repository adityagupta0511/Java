// ---------------- NIO Files Class in Java ----------------

/*

Definition:
-----------
NIO (New Input/Output) is a modern
File Handling API introduced in Java 7.

The Files class provides various
methods to create, read, write,
copy, move, and delete files.

It is easier and more efficient
than traditional File Handling.

Package:
--------
java.nio.file

Important Classes:
------------------
1. Files
2. Path
3. Paths

Important Methods:
------------------
1. writeString()
   -> Write data into file

2. readString()
   -> Read data from file

3. exists()
   -> Check file existence

4. delete()
   -> Delete file

5. copy()
   -> Copy file

6. move()
   -> Move/Rename file

Advantages:
-----------
1. Modern API
2. Less Code
3. Faster Operations
4. Better Exception Handling
5. Easy File Management

Example:
--------
File:

student.txt

Content:

Hello Java
Welcome to NIO File Handling

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Path path =
        Path.of("student.txt");

Files.writeString(
        path,
        "Hello Java");

String data =
        Files.readString(path);

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import Files and Path classes.
2. Create Path object.
3. Write data using writeString().
4. Read data using readString().
5. Display file content.
6. Handle IOException.
7. End Program.

Time Complexity:
----------------
O(n)

n = Number of Characters Read/Written

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Modern File Handling Systems
2. Enterprise Applications
3. Cloud Storage Systems
4. Document Management Systems
5. Log File Processing
6. Data Migration Tools
7. Backup Applications

*/

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class file20 {

    public static void main(String[] args) {

        try {

            // Create Path Object
            Path path =
                    Path.of("student.txt");

            // Write Data into File
            Files.writeString(
                    path,
                    "Hello Java\nWelcome to NIO File Handling");

            // Read Data from File
            String data =
                    Files.readString(path);

            // Display File Content
            System.out.println(
                    "File Content:");

            System.out.println(data);

        }
        catch(IOException e) {

            // Display Exception
            System.out.println("Error : " + e);
        }

        /*
        Output:

        File Content:

        Hello Java
        Welcome to NIO File Handling

        */
    }
}