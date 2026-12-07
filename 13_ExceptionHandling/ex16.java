// ---------------- Important Methods of Exception Class ----------------

/*

Definition:
-----------
The Exception class provides several
useful methods to obtain information
about an Exception.

These methods help programmers
understand, debug, and handle errors
more effectively.

----------------------------------------------------------
Why Use Exception Methods?
----------------------------------------------------------

1. Identify the Error.
2. Display Error Messages.
3. Find Exception Type.
4. Debug Programs.
5. Analyze Runtime Problems.

----------------------------------------------------------
Important Methods:
----------------------------------------------------------

1. getMessage()
2. toString()
3. printStackTrace()

----------------------------------------------------------
1. getMessage()
----------------------------------------------------------

Returns only the Exception Message.

Syntax:
-------

exception.getMessage()

Example Output:
---------------

/ by zero

----------------------------------------------------------
2. toString()
----------------------------------------------------------

Returns:

Exception Class Name + Message

Syntax:
-------

exception.toString()

Example Output:
---------------

java.lang.ArithmeticException: / by zero

----------------------------------------------------------
3. printStackTrace()
----------------------------------------------------------

Displays complete Exception Details.

Includes:

1. Exception Name
2. Error Message
3. Line Number
4. Method Call Stack

Syntax:
-------

exception.printStackTrace()

----------------------------------------------------------
Exception Hierarchy:
----------------------------------------------------------

Object
   |
Throwable
   |
Exception
   |
ArithmeticException

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Generate an Exception.
3. Handle Exception using catch.
4. Call getMessage().
5. Call toString().
6. Call printStackTrace().
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Debugging Programs
2. Error Logging
3. Enterprise Applications
4. Banking Systems
5. Web Applications

*/

public class ex16 {

    public static void main(String[] args) {

        // Start Message
        System.out.println(
                "Program Started");

        try {

            // Generate Exception
            int result = 10 / 0;

            // Display Result
            System.out.println(result);
        }

        // Handle Exception
        catch (Exception exception) {

            // getMessage()
            System.out.println(
                    "Using getMessage()");

            System.out.println(
                    exception.getMessage());

            System.out.println();

            // toString()
            System.out.println(
                    "Using toString()");

            System.out.println(
                    exception.toString());

            System.out.println();

            // printStackTrace()
            System.out.println(
                    "Using printStackTrace()");

            exception.printStackTrace();
        }

        // Program Continues
        System.out.println(
                "Program Ended Successfully");

        /*
        Sample Output:

        Program Started

        Using getMessage()

        / by zero

        Using toString()

        java.lang.ArithmeticException: / by zero

        Using printStackTrace()

        java.lang.ArithmeticException: / by zero
            at P.main(P.java:95)

        Program Ended Successfully

        */
    }
}