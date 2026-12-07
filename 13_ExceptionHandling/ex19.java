// ---------------- Multi-Catch Block ----------------

/*

Definition:
-----------
A Multi-Catch Block allows a single
catch block to handle multiple types
of Exceptions.

It was introduced in Java 7.

Instead of writing separate catch
blocks, multiple Exceptions can be
handled using a single catch block.

----------------------------------------------------------
Why Use Multi-Catch Block?
----------------------------------------------------------

Without Multi-Catch:

More Code
More catch Blocks
Less Readability

With Multi-Catch:

Less Code
Better Readability
Easy Maintenance

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    // Risky Code

}

catch(Exception1 | Exception2
        exception) {

    // Handling Code

}

----------------------------------------------------------
How It Works?
----------------------------------------------------------

Exception Occurs
       |
       v
Check Exception Type
       |
       v
Matches Any Exception
Inside Multi-Catch
       |
       v
catch Block Executes

----------------------------------------------------------
Important Rules:
----------------------------------------------------------

1. Use Pipe Symbol ( | ).

2. Exception Variable is Common.

3. Exceptions must not have
   Parent-Child Relationship.

Invalid Example:
----------------

catch(Exception |
      ArithmeticException e)

Compiler Error

Reason:

ArithmeticException is a child
of Exception.

----------------------------------------------------------
Valid Example:
----------------------------------------------------------

catch(ArithmeticException |
      NullPointerException e)

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Execute Risky Code.
3. Exception Occurs.
4. Check Multi-Catch Block.
5. Handle Matching Exception.
6. Continue Program Execution.
7. Display Output.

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
4. Web Applications
5. Enterprise Software

*/

public class ex19 {

    public static void main(String[] args) {

        // Start Message
        System.out.println(
                "Program Started");

        try {

            // Null Reference
            String name = null;

            // Generate Exception
            System.out.println(
                    name.length());

            // Another Risky Operation
            int result = 10 / 0;

            System.out.println(result);
        }

        // Multi-Catch Block
        catch (ArithmeticException |
               NullPointerException exception) {

            // Handle Both Exceptions
            System.out.println(
                    "Exception Handled");
        }

        // Program Continues
        System.out.println(
                "Program Ended Successfully");

        /*
        Output:

        Program Started

        Exception Handled

        Program Ended Successfully

        */
    }
}