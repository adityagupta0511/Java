// ---------------- Complete Exception Handling Example ----------------

/*

Definition:
-----------
This program demonstrates the complete
Exception Handling flow in Java.

Topics Covered:
---------------
1. try Block
2. catch Block
3. finally Block
4. ArithmeticException
5. Program Continuation

This is a real-world style example
that combines all basic Exception
Handling concepts together.

----------------------------------------------------------
Why Complete Exception Handling?
----------------------------------------------------------

Without Exception Handling:

1. Program Terminates Abnormally.
2. Remaining Statements Do Not Execute.

With Exception Handling:

1. Exception Gets Handled.
2. Program Continues Normally.
3. User Gets Proper Error Message.
4. Resources Can Be Released Safely.

----------------------------------------------------------
Exception Handling Flow:
----------------------------------------------------------

Program Starts
      |
      v
try Block Executes
      |
      v
Exception Occurs
      |
      v
catch Block Executes
      |
      v
finally Block Executes
      |
      v
Program Continues
      |
      v
Program Ends

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    // Risky Code

}

catch(ExceptionType exception) {

    // Handle Exception

}

finally {

    // Cleanup Code

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Execute try Block.
3. Perform Risky Operation.
4. Exception Occurs.
5. Transfer Control to catch Block.
6. Handle Exception.
7. Execute finally Block.
8. Continue Program Execution.
9. Display Output.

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
3. E-Commerce Applications
4. File Handling
5. Database Applications
6. Enterprise Applications

*/

public class ex23 {

    public static void main(String[] args) {

        // Start Message
        System.out.println(
                "Program Started");

        try {

            // First Number
            int number1 = 100;

            // Second Number
            int number2 = 0;

            // Risky Division Operation
            int result =
                    number1 / number2;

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

        // Always Executes
        finally {

            // Cleanup Code
            System.out.println(
                    "Finally Block Executed");
        }

        // Program Continues Normally
        System.out.println(
                "Program Ended Successfully");

        /*
        Output:

        Program Started

        Cannot Divide By Zero

        Finally Block Executed

        Program Ended Successfully

        */
    }
}