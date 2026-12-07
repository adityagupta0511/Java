// ---------------- try and catch Block ----------------

/*

Definition:
-----------
The try and catch blocks are used to
handle Exceptions in Java.

The try block contains risky code that
may generate an Exception.

The catch block handles the Exception
and prevents abnormal termination of
the program.

----------------------------------------------------------
Why Use try and catch?
----------------------------------------------------------

Without try and catch:

1. Program Terminates Abnormally.
2. Remaining Statements Do Not Execute.

With try and catch:

1. Exception Gets Handled.
2. Program Continues Normally.
3. Remaining Statements Execute.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    // Risky Code

}

catch(ExceptionType exception) {

    // Handling Code

}

----------------------------------------------------------
Flow of Execution:
----------------------------------------------------------

Case 1: Exception Occurs

try Block
     |
Exception Generated
     |
catch Block Executes
     |
Program Continues

----------------------------------------------------------

Case 2: No Exception Occurs

try Block Executes
     |
catch Block Skipped
     |
Program Continues

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Write Risky Code inside try Block.
3. Execute the try Block.
4. Exception Occurs.
5. Control Transfers to catch Block.
6. Handle the Exception.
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
1. Banking Systems
2. ATM Software
3. File Handling
4. Database Applications
5. Web Applications
6. Input Validation Systems

*/

public class ex3 {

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

        // Program Continues Normally
        System.out.println("Program Ended Successfully");

        /*
        Output:

        Program Started

        Cannot Divide By Zero

        Program Ended Successfully

        */
    }
}