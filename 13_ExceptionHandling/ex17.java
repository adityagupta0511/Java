// ---------------- try-with-resources ----------------

/*

Definition:
-----------
try-with-resources is a feature introduced
in Java 7 that automatically closes
resources after use.

A Resource is an object that must be
closed after program execution.

Examples:
---------
1. FileInputStream
2. FileOutputStream
3. BufferedReader
4. Scanner
5. Database Connection

----------------------------------------------------------
Why Use try-with-resources?
----------------------------------------------------------

Before Java 7:

1. Resources were closed manually.
2. finally block was required.
3. Programmer could forget to close
   the resource.
4. Memory leaks could occur.

With try-with-resources:

1. Resources are closed automatically.
2. No need for finally block.
3. Cleaner Code.
4. Better Resource Management.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try(Resource resource = new Resource()) {

    // Code

}

catch(Exception exception) {

    // Handling Code

}

----------------------------------------------------------
How It Works?
----------------------------------------------------------

Resource Created
        |
        v
try Block Executes
        |
        v
Resource Automatically Closed
        |
        v
Program Continues

----------------------------------------------------------
Important Rule:
----------------------------------------------------------

The Resource must implement:

AutoCloseable Interface

Examples:
---------

✓ FileInputStream
✓ FileOutputStream
✓ BufferedReader
✓ Scanner

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Create Resource inside try().
3. Execute Operations.
4. Resource Used.
5. try Block Ends.
6. Resource Automatically Closed.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. File Handling
2. Database Applications
3. Network Programming
4. Enterprise Applications
5. Resource Management Systems

*/

import java.io.FileInputStream;
import java.io.IOException;

public class ex17 {

    public static void main(String[] args) {

        // Start Message
        System.out.println(
                "Program Started");

        try (

                // Create Resource
                FileInputStream file =
                        new FileInputStream("abc.txt")

        ) {

            // Resource Successfully Opened
            System.out.println(
                    "File Opened Successfully");
        }

        // Handle Exception
        catch (IOException exception) {

            // Display Error Message
            System.out.println(
                    exception.getMessage());
        }

        // Program Continues
        System.out.println(
                "Program Ended Successfully");

        /*
        Possible Output 1:

        Program Started

        File Opened Successfully

        Program Ended Successfully

        ------------------------------------------------

        Possible Output 2:

        Program Started

        abc.txt (The system cannot find the file specified)

        Program Ended Successfully

        */
    }
}