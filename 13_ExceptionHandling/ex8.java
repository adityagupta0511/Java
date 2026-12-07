// ---------------- throws Keyword ----------------

/*

Definition:
-----------
The throws keyword is used to declare
an Exception in the method signature.

It informs the compiler and the caller
that the method may generate an Exception.

The responsibility of handling the
Exception is transferred to the method
that calls it.

----------------------------------------------------------
Why Use throws Keyword?
----------------------------------------------------------

1. To Declare Possible Exceptions.
2. To Inform the Calling Method.
3. To Improve Code Readability.
4. To Handle Checked Exceptions.
5. To Avoid Compilation Errors.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

returnType methodName()
        throws ExceptionType {

    // Code

}

Example:
--------

static void readFile()
        throws IOException {

}

----------------------------------------------------------
Important Points:
----------------------------------------------------------

1. throws is used in Method Declaration.

2. It does not handle the Exception.

3. It only declares the Exception.

4. Mainly used with Checked Exceptions.

5. Multiple Exceptions can be declared.

Example:

throws IOException,
       SQLException

----------------------------------------------------------
Flow of Execution:
----------------------------------------------------------

Method Called
      |
Exception Occurs
      |
Method Declares Exception
using throws
      |
Control Transfers to
Calling Method
      |
Calling Method Handles Exception

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Method.
2. Declare Exception using throws.
3. Throw an Exception inside Method.
4. Call the Method.
5. Handle Exception using try-catch.
6. Display Output.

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
5. Input/Output Operations

*/

import java.io.IOException;

public class ex8 {

    // Method Declaration with throws
    static void checkFile()
            throws IOException {

        // Manually Throw Exception
        throw new IOException(
                "File Not Found");
    }

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        try {

            // Method Call
            checkFile();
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
        Output:

        Program Started

        File Not Found

        Program Ended Successfully

        */
    }
}