// ---------------- What is Exception Handling in Java ----------------

/*

Definition:
-----------
Exception Handling is a mechanism in Java
used to handle Runtime Errors.

It prevents abnormal termination of a program
and maintains normal program flow.

----------------------------------------------------------
What is an Exception?
----------------------------------------------------------

An Exception is an unwanted event that
occurs during program execution and
disrupts the normal flow of the program.

Examples:
---------
1. Division by Zero
2. Array Index Out of Bounds
3. Null Pointer Access
4. File Not Found
5. Invalid Input

----------------------------------------------------------
Why Exception Handling?
----------------------------------------------------------

Without Exception Handling:

Program Terminates Abnormally.

With Exception Handling:

Program Continues Execution Normally.

----------------------------------------------------------
Exception Hierarchy:
----------------------------------------------------------

Object
   |
Throwable
   |
-------------------------
|                       |
Error               Exception
                        |
               RuntimeException

----------------------------------------------------------
Keywords Used:
----------------------------------------------------------

1. try
2. catch
3. finally
4. throw
5. throws

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    // Risky Code

}

catch(ExceptionType e) {

    // Handling Code

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Write Risky Code.
2. Place it inside try Block.
3. Handle Exception using catch Block.
4. Execute remaining Code.
5. Display Output.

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

*/

public class ex1 {

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        // Risky Code Block
        try {

            // First Number
            int number1 = 10;

            // Second Number
            int number2 = 0;

            // Division Operation
            int result = number1 / number2;

            // Display Result
            System.out.println(result);
        }

        // Handle Arithmetic Exception
        catch (ArithmeticException exception) {

            // Error Message
            System.out.println("Cannot Divide By Zero");
        }

        // End Message
        System.out.println("Program Ended");

        /*
        Output:

        Program Started

        Cannot Divide By Zero

        Program Ended

        */
    }
}