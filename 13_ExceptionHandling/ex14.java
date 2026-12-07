// ---------------- User Defined Exception ----------------

/*

Definition:
-----------
A User Defined Exception (Custom Exception)
is an Exception created by the programmer
according to application requirements.

Java provides many built-in Exceptions,
but sometimes we need custom Exceptions
for specific business rules.

----------------------------------------------------------
Why User Defined Exception?
----------------------------------------------------------

Built-in Exceptions handle common errors.

Examples:
---------
1. ArithmeticException
2. NullPointerException
3. NumberFormatException

However, for application-specific rules,
we create our own Exceptions.

Examples:
---------
1. Invalid Age
2. Insufficient Balance
3. Invalid Salary
4. Invalid Marks
5. Invalid Account Number

----------------------------------------------------------
Steps to Create User Defined Exception
----------------------------------------------------------

1. Create a Class.
2. Extend Exception Class.
3. Create Constructor.
4. Use throw Keyword.
5. Handle using try-catch.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class CustomException
        extends Exception {

    CustomException(String message) {

        super(message);
    }
}

----------------------------------------------------------
Exception Hierarchy:
----------------------------------------------------------

Object
   |
Throwable
   |
Exception
   |
CustomException

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Custom Exception Class.
2. Extend Exception Class.
3. Create Constructor.
4. Create Validation Method.
5. Check Condition.
6. Throw Custom Exception.
7. Handle Exception using catch.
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
2. Student Management Systems
3. ATM Software
4. E-Commerce Applications
5. Employee Management Systems

*/

// Custom Exception Class
class InvalidAgeException extends Exception {

    // Constructor
    InvalidAgeException(String message) {

        // Call Parent Constructor
        super(message);
    }
}

public class ex14 {

    // Age Validation Method
    static void checkAge(int age)
            throws InvalidAgeException {

        // Check Age Condition
        if (age < 18) {

            // Throw Custom Exception
            throw new InvalidAgeException(
                    "Age Must Be 18 Or Above");
        }

        // Valid Age Message
        System.out.println(
                "Eligible For Voting");
    }

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        try {

            // Method Call
            checkAge(15);
        }

        // Handle Custom Exception
        catch (InvalidAgeException exception) {

            // Display Error Message
            System.out.println(
                    exception.getMessage());
        }

        // Program Continues Normally
        System.out.println(
                "Program Ended Successfully");

        /*
        Output:

        Program Started

        Age Must Be 18 Or Above

        Program Ended Successfully

        */
    }
}