// ---------------- Multiple catch Blocks ----------------

/*

Definition:
-----------
Multiple catch blocks are used when
a single try block can generate
different types of Exceptions.

Each catch block handles a specific
type of Exception.

----------------------------------------------------------
Why Use Multiple catch Blocks?
----------------------------------------------------------

Without Multiple catch Blocks:

1. All Exceptions handled together.
2. Difficult to identify exact Error.

With Multiple catch Blocks:

1. Different Exceptions handled separately.
2. Easy Error Identification.
3. Better Program Maintenance.

----------------------------------------------------------
Important Rule:
----------------------------------------------------------

Specific Exception must come first.

Parent Exception must come last.

Correct Order:
--------------

catch(ArrayIndexOutOfBoundsException e)

catch(ArithmeticException e)

catch(Exception e)

Wrong Order:
------------

catch(Exception e)

catch(ArithmeticException e)

Reason:
-------

Exception is Parent Class.

Compiler will generate an Error.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    // Risky Code

}

catch(ExceptionType1 exception) {

    // Handle Exception 1

}

catch(ExceptionType2 exception) {

    // Handle Exception 2

}

catch(Exception exception) {

    // Handle Remaining Exceptions

}

----------------------------------------------------------
Flow of Execution:
----------------------------------------------------------

try Block
     |
Exception Occurs
     |
Matching catch Block Found
     |
Execute catch Block
     |
Program Continues

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Execute try Block.
3. Exception Occurs.
4. JVM Searches Matching catch Block.
5. Execute Matching catch Block.
6. Skip Remaining catch Blocks.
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
6. Enterprise Applications

*/

public class ex5 {

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        try {

            // Create Array
            int[] numbers = new int[5];

            // Invalid Index Access
            numbers[10] = 100;

            // Division Operation
            int result = 10 / 0;

            // Display Result
            System.out.println(result);
        }

        // Handle Arithmetic Exception
        catch (ArithmeticException exception) {

            System.out.println("Arithmetic Exception Occurred");
        }

        // Handle Array Exception
        catch (ArrayIndexOutOfBoundsException exception) {

            System.out.println("Array Index Out Of Bounds Exception");
        }

        // Parent Exception
        catch (Exception exception) {

            System.out.println("General Exception Occurred");
        }

        // Program Continues Normally
        System.out.println("Program Ended Successfully");

        /*
        Output:

        Program Started

        Array Index Out Of Bounds Exception

        Program Ended Successfully

        */
    }
}