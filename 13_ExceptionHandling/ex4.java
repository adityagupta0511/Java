// ---------------- finally Block ----------------

/*

Definition:
-----------
The finally block is used to execute
important cleanup code.

A finally block always executes
whether an Exception occurs or not.

It is generally used for releasing
resources and cleanup operations.

----------------------------------------------------------
Why Use finally Block?
----------------------------------------------------------

Without finally:

1. Cleanup Code May Not Execute.
2. Resources May Remain Open.
3. Memory May Be Wasted.

With finally:

1. Cleanup Code Always Executes.
2. Resources Are Released Properly.
3. Program Becomes More Reliable.

----------------------------------------------------------
When Does finally Execute?
----------------------------------------------------------

Case 1: Exception Occurs

try Block
    |
Exception Generated
    |
catch Block Executes
    |
finally Block Executes

----------------------------------------------------------

Case 2: No Exception Occurs

try Block Executes
    |
catch Block Skipped
    |
finally Block Executes

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    // Risky Code

}

catch(ExceptionType exception) {

    // Handling Code

}

finally {

    // Cleanup Code

}

----------------------------------------------------------
Common Uses:
----------------------------------------------------------

1. Closing Files
2. Closing Database Connections
3. Closing Network Connections
4. Releasing Resources
5. Cleanup Operations

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Execute try Block.
3. If Exception Occurs,
   Execute catch Block.
4. Execute finally Block.
5. Continue Program Execution.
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
4. Web Applications
5. Network Programming

*/

public class ex4 {

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        // try Block
        try {

            // First Number
            int number1 = 10;

            // Second Number
            int number2 = 0;

            // Risky Operation
            int result = number1 / number2;

            // Display Result
            System.out.println("Result : " + result);
        }

        // catch Block
        catch (ArithmeticException exception) {

            // Handle Exception
            System.out.println("Cannot Divide By Zero");
        }

        // finally Block
        finally {

            // Always Executes
            System.out.println("Finally Block Executed");
        }

        // Program Continues
        System.out.println("Program Ended Successfully");

        /*
        Output:

        Program Started

        Cannot Divide By Zero

        Finally Block Executed

        Program Ended Successfully

        */
    }
}