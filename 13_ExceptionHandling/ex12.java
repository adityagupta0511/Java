// ---------------- ArrayIndexOutOfBoundsException ----------------

/*

Definition:
-----------
ArrayIndexOutOfBoundsException occurs when
we try to access an array element using
an invalid index.

It is a Runtime Exception and is generated
automatically by JVM.

Valid Array Index Range:

0 to (Array Size - 1)

----------------------------------------------------------
What is Array Index?
----------------------------------------------------------

Array Index represents the position of
an element inside an array.

Example:

int[] numbers = {10, 20, 30};

Index:

numbers[0] = 10
numbers[1] = 20
numbers[2] = 30

----------------------------------------------------------
When Does It Occur?
----------------------------------------------------------

If we access:

1. Index Greater Than Array Size
2. Negative Index

Example:

numbers[5]

or

numbers[-1]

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
IndexOutOfBoundsException
   |
ArrayIndexOutOfBoundsException

----------------------------------------------------------
Why Handle ArrayIndexOutOfBoundsException?
----------------------------------------------------------

1. Prevent Program Crash.
2. Improve Program Reliability.
3. Maintain Program Flow.
4. Avoid Unexpected Errors.
5. Make Programs More Robust.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    // Array Access Code

}

catch(ArrayIndexOutOfBoundsException exception) {

    // Handling Code

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Create an Array.
3. Access an Invalid Index.
4. Exception Occurs.
5. Handle Exception using catch.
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
1. Student Management Systems
2. Banking Applications
3. Inventory Systems
4. Data Processing Programs
5. Array-Based Applications

*/

public class ex12 {

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        try {

            // Create Array
            int[] numbers = {10, 20, 30};

            // Access Invalid Index
            System.out.println(
                    numbers[5]);
        }

        // Handle ArrayIndexOutOfBoundsException
        catch (ArrayIndexOutOfBoundsException exception) {

            // Display Error Message
            System.out.println(
                    "Invalid Array Index");
        }

        // Program Continues Normally
        System.out.println(
                "Program Ended Successfully");

        /*
        Output:

        Program Started

        Invalid Array Index

        Program Ended Successfully

        */
    }
}