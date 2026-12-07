// ---------------- Checked vs Unchecked Exception ----------------

/*

Definition:
-----------
Exceptions in Java are divided into
two main categories:

1. Checked Exception
2. Unchecked Exception

The main difference is when the
Exception is checked.

----------------------------------------------------------
1. Checked Exception
----------------------------------------------------------

Definition:
-----------
Checked Exceptions are checked by
the Compiler at Compile Time.

The Compiler forces the programmer
to handle or declare these Exceptions.

If not handled, the program will
not compile.

Examples:
---------

1. IOException
2. SQLException
3. FileNotFoundException
4. ClassNotFoundException

----------------------------------------------------------
2. Unchecked Exception
----------------------------------------------------------

Definition:
-----------
Unchecked Exceptions are checked
at Runtime by JVM.

The Compiler does not force the
programmer to handle them.

Examples:
---------

1. ArithmeticException
2. NullPointerException
3. NumberFormatException
4. ArrayIndexOutOfBoundsException

----------------------------------------------------------
Comparison Table
----------------------------------------------------------

+----------------------+--------------------------+----------------------+
| Feature              | Checked Exception        | Unchecked Exception  |
+----------------------+--------------------------+----------------------+
| Checked By           | Compiler                 | JVM                  |
| Occurs At            | Compile Time             | Runtime              |
| Handling Mandatory   | Yes                      | No                   |
| Parent Class         | Exception                | RuntimeException     |
| Example              | IOException              | ArithmeticException  |
+----------------------+--------------------------+----------------------+

----------------------------------------------------------
Exception Hierarchy
----------------------------------------------------------

Object
   |
Throwable
   |
Exception
   |
-----------------------------
|                           |
IOException         RuntimeException
                            |
                   ArithmeticException
                   NullPointerException

----------------------------------------------------------
Why Learn This?
----------------------------------------------------------

1. Very Important Interview Question.
2. Helps Understand Exception Handling.
3. Required for File Handling.
4. Used in Enterprise Applications.
5. Improves Error Management.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Generate Checked Exception.
3. Handle Checked Exception.
4. Generate Unchecked Exception.
5. Handle Unchecked Exception.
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
3. Banking Systems
4. Enterprise Software
5. Web Applications

*/

import java.io.IOException;

public class ex18 {

    // Method with Checked Exception
    static void checkFile()
            throws IOException {

        // Generate Checked Exception
        throw new IOException(
                "File Not Found");
    }

    public static void main(String[] args) {

        // Start Message
        System.out.println(
                "Program Started");

        // Checked Exception Handling
        try {

            // Method Call
            checkFile();
        }

        catch (IOException exception) {

            // Display Checked Exception
            System.out.println(
                    "Checked Exception : "
                            + exception.getMessage());
        }

        // Unchecked Exception Handling
        try {

            // Generate Runtime Exception
            int result = 10 / 0;

            System.out.println(result);
        }

        catch (ArithmeticException exception) {

            // Display Unchecked Exception
            System.out.println(
                    "Unchecked Exception : "
                            + exception.getMessage());
        }

        // Program Continues
        System.out.println(
                "Program Ended Successfully");

        /*
        Output:

        Program Started

        Checked Exception : File Not Found

        Unchecked Exception : / by zero

        Program Ended Successfully

        */
    }
}