// ---------------- ArithmeticException ----------------

/*

Definition:
-----------
ArithmeticException occurs when an
illegal arithmetic operation is performed.

It is a Runtime Exception and is generated
automatically by JVM.

Most Common Cause:
------------------
Division By Zero

Example:
--------

10 / 0

Result:

ArithmeticException

----------------------------------------------------------
What is ArithmeticException?
----------------------------------------------------------

ArithmeticException is a subclass of
RuntimeException.

It occurs when mathematical operations
cannot be performed correctly.

Common Causes:
--------------

1. Division By Zero
2. Modulus By Zero

----------------------------------------------------------
Exception Hierarchy:
----------------------------------------------------------

Object
   |
Throwable
   |
Exception
   |
RuntimeException
   |
ArithmeticException

----------------------------------------------------------
Why Handle ArithmeticException?
----------------------------------------------------------

1. Prevent Program Crash.
2. Maintain Program Flow.
3. Display User-Friendly Messages.
4. Improve Program Reliability.
5. Avoid Unexpected Termination.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    // Risky Arithmetic Operation

}

catch(ArithmeticException exception) {

    // Handling Code

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Declare Two Numbers.
3. Assign Zero to Divisor.
4. Perform Division.
5. ArithmeticException Occurs.
6. Handle Exception using catch.
7. Continue Program Execution.
8. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Calculator Applications
2. Banking Systems
3. Financial Software
4. Billing Systems
5. Mathematical Programs

*/

public class ex10 {

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        try {

            // First Number
            int number1 = 100;

            // Second Number
            int number2 = 0;

            // Division Operation
            int result = number1 / number2;

            // Display Result
            System.out.println(
                    "Result : " + result);
        }

        // Handle ArithmeticException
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

        Cannot Divide By Zero

        Program Ended Successfully

        */
    }
}