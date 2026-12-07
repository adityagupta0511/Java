// ---------------- Difference Between throw and throws ----------------

/*

Definition:
-----------
Both throw and throws are used in
Exception Handling, but their purposes
are completely different.

throw:
------
Used to manually create and throw
an Exception.

throws:
-------
Used to declare that a method may
generate an Exception.

----------------------------------------------------------
Difference Between throw and throws
----------------------------------------------------------

+----------------+-----------------------------+-----------------------------+
| Feature        | throw                       | throws                      |
+----------------+-----------------------------+-----------------------------+
| Purpose        | Throws Exception            | Declares Exception          |
| Used In        | Method Body                 | Method Declaration          |
| Exception Type | One Exception at a Time     | Multiple Exceptions         |
| Followed By    | Exception Object            | Exception Class Name        |
| Handling       | Creates Exception           | Passes Responsibility       |
+----------------+-----------------------------+-----------------------------+

----------------------------------------------------------
Syntax:
----------------------------------------------------------

throw:

throw new ExceptionType("Message");

Example:

throw new ArithmeticException(
        "Invalid Operation");

----------------------------------------------------------

throws:

returnType methodName()
        throws ExceptionType {

}

Example:

static void checkFile()
        throws IOException {

}

----------------------------------------------------------
Why Learn Both?
----------------------------------------------------------

1. Frequently Asked Interview Question.
2. Important for Exception Handling.
3. Helps Understand Exception Flow.
4. Used in Real Projects.
5. Required for Checked Exceptions.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Method.
2. Declare Exception using throws.
3. Generate Exception using throw.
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
2. Banking Applications
3. Database Systems
4. Web Applications
5. Enterprise Software

*/

import java.io.IOException;

public class ex9 {

    // Method Declaration using throws
    static void checkFile()
            throws IOException {

        // throw Keyword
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