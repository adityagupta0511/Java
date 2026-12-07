// ---------------- Exception Propagation ----------------

/*

Definition:
-----------
Exception Propagation is the process
in which an Exception moves from one
method to another method until it is
handled.

If a method does not handle an Exception,
the Exception is automatically passed to
the calling method.

This process continues until a matching
catch block is found.

----------------------------------------------------------
What is Exception Propagation?
----------------------------------------------------------

Method 1 Generates Exception
           |
           v
Method 2 Receives Exception
           |
           v
Method 3 Receives Exception
           |
           v
catch Block Handles Exception

This movement of Exception from one
method to another is called
Exception Propagation.

----------------------------------------------------------
Why Exception Propagation?
----------------------------------------------------------

1. Reduces Repeated Code.
2. Centralized Exception Handling.
3. Improves Code Readability.
4. Easier Maintenance.
5. Better Program Design.

----------------------------------------------------------
Important Points:
----------------------------------------------------------

1. Runtime Exceptions are propagated
   automatically by JVM.

2. Checked Exceptions must be
   declared using throws.

3. Propagation continues until
   Exception is handled.

4. If no catch block is found,
   program terminates abnormally.

----------------------------------------------------------
Flow of Execution:
----------------------------------------------------------

m1()
 |
Exception Generated
 |
m2()
 |
Exception Propagated
 |
main()
 |
catch Block Handles Exception

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Call Method m2().
3. m2() Calls m1().
4. Exception Occurs in m1().
5. Exception Propagates to m2().
6. Exception Propagates to main().
7. catch Block Handles Exception.
8. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Applications
2. File Handling
3. Database Applications
4. Enterprise Software
5. Multi-Layer Applications

*/

public class ex15 {

    // Method 1
    static void m1() {

        // Display Message
        System.out.println(
                "Inside m1()");

        // Exception Generated
        int result = 10 / 0;
    }

    // Method 2
    static void m2() {

        // Display Message
        System.out.println(
                "Inside m2()");

        // Method Call
        m1();
    }

    public static void main(String[] args) {

        // Start Message
        System.out.println(
                "Program Started");

        try {

            // Method Call
            m2();
        }

        // Handle Exception
        catch (ArithmeticException exception) {

            // Display Error Message
            System.out.println(
                    "Cannot Divide By Zero");
        }

        // Program Continues Normally
        System.out.println(
                "Program Ended Successfully");

        /*
        Output:

        Program Started

        Inside m2()

        Inside m1()

        Cannot Divide By Zero

        Program Ended Successfully

        */
    }
}