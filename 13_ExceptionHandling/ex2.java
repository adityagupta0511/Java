// ---------------- Runtime Error Without Exception Handling ----------------

/*

Definition:
-----------
A Runtime Error is an error that occurs
while the program is executing.

These errors are not detected during
compilation but occur during execution.

----------------------------------------------------------
What Happens Without Exception Handling?
----------------------------------------------------------

If an Exception occurs and is not handled:

1. Program Terminates Abnormally.
2. Remaining Statements Do Not Execute.
3. JVM Displays Exception Information.
4. Program Flow Stops Immediately.

----------------------------------------------------------
Example:
----------------------------------------------------------

10 / 0

Result:

ArithmeticException

----------------------------------------------------------
Why Learn This?
----------------------------------------------------------

Understanding Runtime Errors helps us
understand the importance of Exception
Handling in Java.

----------------------------------------------------------
Exception Generated:
----------------------------------------------------------

ArithmeticException

Reason:

Division By Zero

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Declare Two Numbers.
3. Assign Zero to Divisor.
4. Perform Division.
5. Runtime Exception Occurs.
6. Program Terminates.
7. Remaining Statements Do Not Execute.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Understanding Runtime Errors
2. Learning Exception Handling
3. Debugging Java Programs
4. Error Analysis
5. Interview Preparation

*/

public class ex2 {

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        // First Number
        int number1 = 10;

        // Second Number
        int number2 = 0;

        // Division Operation
        // Runtime Error Occurs Here
        int result = number1 / number2;

        // Display Result
        System.out.println("Result : " + result);

        // This Statement Will Not Execute
        System.out.println("Program Ended");

        /*
        Output:

        Program Started

        Exception in thread "main"
        java.lang.ArithmeticException:
        / by zero

        Program Terminates Abnormally

        */
    }
}