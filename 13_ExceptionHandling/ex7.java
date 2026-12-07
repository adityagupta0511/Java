// ---------------- throw Keyword ----------------

/*

Definition:
-----------
The throw keyword is used to
manually create and throw an
Exception in Java.

Normally, Exceptions are generated
by JVM automatically.

Using throw, a programmer can
generate an Exception explicitly.

----------------------------------------------------------
Why Use throw Keyword?
----------------------------------------------------------

1. To Validate Data.
2. To Enforce Business Rules.
3. To Stop Invalid Operations.
4. To Create Custom Error Conditions.
5. To Improve Program Security.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

throw new ExceptionType("Message");

Example:
--------

throw new ArithmeticException(
        "Invalid Operation");

----------------------------------------------------------
Important Points:
----------------------------------------------------------

1. throw Keyword is used inside
   a Method or Block.

2. It throws only one Exception
   at a time.

3. After throw Statement,
   remaining statements do not execute.

4. Control immediately transfers
   to the nearest matching catch Block.

----------------------------------------------------------
Flow of Execution:
----------------------------------------------------------

Condition Check
       |
Condition Fails
       |
throw Statement
       |
Exception Created
       |
catch Block Handles Exception
       |
Program Continues

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Read Age Value.
3. Check Eligibility Condition.
4. If Age < 18,
   throw Exception.
5. Transfer Control to catch Block.
6. Display Error Message.
7. Continue Program Execution.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Age Validation
2. Banking Applications
3. Login Systems
4. Form Validation
5. E-Commerce Applications

*/

public class ex7 {

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        try {

            // User Age
            int age = 15;

            // Check Eligibility
            if (age < 18) {

                // Manually Throw Exception
                throw new ArithmeticException(
                        "Not Eligible For Voting");
            }

            // Eligible Message
            System.out.println("Eligible For Voting");
        }

        // Handle Exception
        catch (ArithmeticException exception) {

            // Display Error Message
            System.out.println(
                    exception.getMessage());
        }

        // Program Continues
        System.out.println(
                "Program Ended Successfully");

        /*
        Output:

        Program Started

        Not Eligible For Voting

        Program Ended Successfully

        */
    }
}