// ---------------- try-with-resources in Java ----------------

/*

Definition:
-----------
try-with-resources is a feature
introduced in Java 7.

It is used to automatically close
resources such as:

1. FileReader
2. FileWriter
3. BufferedReader
4. BufferedWriter
5. Scanner
6. Database Connections

The resources declared inside
the try() block are automatically
closed after execution.

This eliminates the need to
explicitly call close().

Advantages:
-----------
1. Automatic Resource Management
2. Cleaner Code
3. Prevents Resource Leaks
4. Improves Readability
5. Better Exception Handling

Important Rule:
---------------
The resource must implement
the AutoCloseable interface.

Example Resources:
------------------
FileReader
FileWriter
BufferedReader
BufferedWriter
Scanner

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try(Resource resource =
        new Resource()) {

    // Code

}
catch(Exception e) {

    // Exception Handling

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import required classes.
2. Create resource inside try().
3. Perform file operation.
4. Resource closes automatically.
5. Handle exceptions using catch().
6. End Program.

Time Complexity:
----------------
O(n)

n = Number of Characters Written

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. File Handling
2. Database Connectivity (JDBC)
3. Network Programming
4. Stream Handling
5. Log File Management
6. Enterprise Applications

*/

import java.io.FileWriter;
import java.io.IOException;

public class file19 {

    public static void main(String[] args) {

        try (

            // Resource Created Inside try
            FileWriter writer =
                    new FileWriter("student.txt")

        ) {

            // Write Data
            writer.write(
                    "Hello Java\nWelcome to File Handling");

            // No Need to Call close()

            System.out.println(
                    "Data Written Successfully");
        }
        catch(IOException e) {

            // Display Exception
            System.out.println("Error : " + e);
        }

        /*
        Output (Console):

        Data Written Successfully


        File Content:

        Hello Java
        Welcome to File Handling


        Note:
        -----
        FileWriter is automatically
        closed after execution.

        */
    }
}