// ---------------- Exception Hierarchy in Java ----------------

/*

Definition:
-----------
Exception Hierarchy represents the
inheritance structure of Exceptions
and Errors in Java.

All Exceptions and Errors are derived
from the Throwable class.

Understanding the hierarchy helps in
handling Exceptions correctly.

----------------------------------------------------------
Why Learn Exception Hierarchy?
----------------------------------------------------------

1. Understand Exception Inheritance.
2. Write Correct catch Blocks.
3. Avoid Compilation Errors.
4. Important for Interviews.
5. Helps in Exception Handling Design.

----------------------------------------------------------
Complete Exception Hierarchy
----------------------------------------------------------

Object
   |
Throwable
   |
------------------------------------------------
|                                              |
Error                                       Exception
   |                                              |
------------------------------------------------   |
|              |             |                    |
OutOfMemory    StackOverflow RuntimeException  Checked Exceptions
Error          Error             |                 |
                                 |                 |
                 --------------------------------  --------------------
                 |          |          |           |        |          |
          Arithmetic   NullPointer  Number    IOException SQLException
          Exception    Exception    FormatEx
                           |
                 ArrayIndexOutOfBoundsException

----------------------------------------------------------
1. Object Class
----------------------------------------------------------

Root class of all Java classes.

----------------------------------------------------------
2. Throwable Class
----------------------------------------------------------

Parent class of:

1. Error
2. Exception

Only Throwable and its child classes
can be thrown using throw keyword.

----------------------------------------------------------
3. Error Class
----------------------------------------------------------

Represents serious problems that
normally cannot be handled by programs.

Examples:
---------

1. OutOfMemoryError
2. StackOverflowError
3. VirtualMachineError

Generally not handled using try-catch.

----------------------------------------------------------
4. Exception Class
----------------------------------------------------------

Represents conditions that applications
can handle.

Types:

1. Checked Exceptions
2. Unchecked Exceptions

----------------------------------------------------------
5. Checked Exceptions
----------------------------------------------------------

Checked at Compile Time.

Must be handled or declared.

Examples:
---------

1. IOException
2. SQLException
3. FileNotFoundException
4. ClassNotFoundException

----------------------------------------------------------
6. RuntimeException
----------------------------------------------------------

Parent class of all Unchecked Exceptions.

Checked at Runtime by JVM.

Examples:
---------

1. ArithmeticException
2. NullPointerException
3. NumberFormatException
4. ArrayIndexOutOfBoundsException

----------------------------------------------------------
Most Common Exceptions
----------------------------------------------------------

ArithmeticException
-------------------
Division By Zero

NullPointerException
--------------------
Accessing null reference

ArrayIndexOutOfBoundsException
------------------------------
Invalid Array Index

NumberFormatException
---------------------
Invalid String to Number Conversion

IOException
-----------
File Handling Error

----------------------------------------------------------
Exception Handling Rule
----------------------------------------------------------

Specific Exception First

Parent Exception Last

Correct:

catch (ArithmeticException e)

catch (Exception e)

----------------------------------------------------------

Wrong:

catch (Exception e)

catch (ArithmeticException e)

Compiler Error

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start Program.
2. Generate Exception.
3. JVM Searches Hierarchy.
4. Find Matching catch Block.
5. Handle Exception.
6. Continue Program Execution.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Java Development
2. Enterprise Applications
3. Banking Systems
4. File Handling
5. Interview Preparation

*/

public class ex21 {

    public static void main(String[] args) {

        // Start Message
        System.out.println(
                "Java Exception Hierarchy");

        // Display Root Class
        System.out.println(
                "Object -> Throwable -> Exception");

        /*
        Output:

        Java Exception Hierarchy

        Object -> Throwable -> Exception

        */
    }
}