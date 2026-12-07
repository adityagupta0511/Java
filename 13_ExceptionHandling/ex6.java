// ---------------- Nested try Block ----------------

/*

Definition:
-----------
A try block written inside another
try block is called a Nested try Block.

The inner try block handles exceptions
specific to a particular task, while
the outer try block handles remaining
exceptions.

----------------------------------------------------------
Why Use Nested try Block?
----------------------------------------------------------

1. Handle Different Exceptions Separately.
2. Improve Program Readability.
3. Better Exception Management.
4. Useful in Complex Applications.

----------------------------------------------------------
Structure:
----------------------------------------------------------

Outer try
    |
    |---- Inner try
    |          |
    |      Inner catch
    |
Outer catch

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    try {

        // Risky Code

    }

    catch(ExceptionType e) {

        // Handle Inner Exception

    }

}

catch(ExceptionType e) {

    // Handle Outer Exception

}

----------------------------------------------------------
Flow of Execution:
----------------------------------------------------------

Case 1:

Exception occurs inside Inner try
and handled by Inner catch.

Outer catch will not execute.

----------------------------------------------------------

Case 2:

Exception occurs inside Outer try
but outside Inner try.

Outer catch executes.

----------------------------------------------------------

Case 3:

Exception not handled by Inner catch.

Control transfers to Outer catch.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Execute Outer try Block.
3. Execute Inner try Block.
4. Exception Occurs.
5. Inner catch handles Exception.
6. Continue Execution.
7. Display Output.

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
3. Database Operations
4. Network Programming
5. Enterprise Applications

*/

public class ex6 {

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        // Outer try Block
        try {

            // Display Message
            System.out.println("Outer try Block Started");

            // Inner try Block
            try {

                // First Number
                int number1 = 10;

                // Second Number
                int number2 = 0;

                // Risky Operation
                int result = number1 / number2;

                // Display Result
                System.out.println(result);
            }

            // Inner catch Block
            catch (ArithmeticException exception) {

                // Handle Exception
                System.out.println("Inner Catch : Cannot Divide By Zero");
            }

            // Statement After Inner try-catch
            System.out.println("Outer try Block Continues");
        }

        // Outer catch Block
        catch (Exception exception) {

            // Handle Remaining Exceptions
            System.out.println("Outer Catch Executed");
        }

        // End Message
        System.out.println("Program Ended Successfully");

        /*
        Output:

        Program Started

        Outer try Block Started

        Inner Catch : Cannot Divide By Zero

        Outer try Block Continues

        Program Ended Successfully

        */
    }
}