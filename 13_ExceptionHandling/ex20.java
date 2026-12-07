// ---------------- Custom Unchecked Exception ----------------

/*

Definition:
-----------
A Custom Unchecked Exception is a
User Defined Exception that extends
RuntimeException.

Like other Unchecked Exceptions,
the Compiler does not force us to
handle or declare it.

It is checked by JVM at Runtime.

----------------------------------------------------------
What is Unchecked Exception?
----------------------------------------------------------

Unchecked Exceptions are subclasses
of RuntimeException.

Examples:
---------

1. ArithmeticException
2. NullPointerException
3. NumberFormatException
4. ArrayIndexOutOfBoundsException

Custom Unchecked Exceptions work
exactly like these Exceptions.

----------------------------------------------------------
Why Create Custom Unchecked Exception?
----------------------------------------------------------

1. Enforce Business Rules.
2. Improve Code Readability.
3. Create Meaningful Error Messages.
4. Handle Application-Specific Errors.
5. Reduce Unnecessary throws Declarations.

Examples:
---------

1. Invalid Salary
2. Invalid Balance
3. Invalid Product Price
4. Invalid Marks
5. Invalid Order Amount

----------------------------------------------------------
Checked vs Unchecked Custom Exception
----------------------------------------------------------

Checked Custom Exception:

class MyException
        extends Exception

----------------------------------------------------------

Unchecked Custom Exception:

class MyException
        extends RuntimeException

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
InvalidSalaryException

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class CustomException
        extends RuntimeException {

    CustomException(String message) {

        super(message);
    }
}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Custom Exception Class.
2. Extend RuntimeException.
3. Create Constructor.
4. Validate Data.
5. Throw Exception if Invalid.
6. Handle Exception using catch.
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
2. Payroll Systems
3. E-Commerce Applications
4. Student Management Systems
5. Enterprise Software

*/

// Custom Unchecked Exception
class InvalidSalaryException
        extends RuntimeException {

    // Constructor
    InvalidSalaryException(
            String message) {

        // Call Parent Constructor
        super(message);
    }
}

public class ex20 {

    // Salary Validation Method
    static void checkSalary(
            int salary) {

        // Check Salary
        if (salary < 10000) {

            // Throw Custom Exception
            throw new InvalidSalaryException(
                    "Salary Must Be At Least 10000");
        }

        // Valid Salary Message
        System.out.println(
                "Valid Salary");
    }

    public static void main(String[] args) {

        // Start Message
        System.out.println(
                "Program Started");

        try {

            // Method Call
            checkSalary(5000);
        }

        // Handle Custom Exception
        catch (InvalidSalaryException exception) {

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

        Salary Must Be At Least 10000

        Program Ended Successfully

        */
    }
}