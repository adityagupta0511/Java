// ---------------- final vs finally ----------------

/*

Definition:
-----------
final and finally are completely
different concepts in Java.

final:
------
A Keyword used with:

1. Variables
2. Methods
3. Classes

finally:
--------
A Block used in Exception Handling.

It always executes whether an
Exception occurs or not.

----------------------------------------------------------
Difference Between final and finally
----------------------------------------------------------

+----------------------+-----------------------------+----------------------------+
| Feature              | final                       | finally                    |
+----------------------+-----------------------------+----------------------------+
| Type                 | Keyword                     | Block                      |
| Used In              | OOP Concepts                | Exception Handling         |
| Purpose              | Restriction                 | Cleanup Code               |
| Inheritance Control  | Yes                         | No                         |
| Exception Handling   | No                          | Yes                        |
+----------------------+-----------------------------+----------------------------+

----------------------------------------------------------
1. final Variable
----------------------------------------------------------

A final variable cannot be changed
once initialized.

Example:

final int x = 100;

x = 200;   // Compile-Time Error

----------------------------------------------------------
2. final Method
----------------------------------------------------------

A final method cannot be overridden
by child classes.

Example:

final void display() {

}

----------------------------------------------------------
3. final Class
----------------------------------------------------------

A final class cannot be inherited.

Example:

final class Test {

}

----------------------------------------------------------
4. finally Block
----------------------------------------------------------

A finally block always executes
whether an Exception occurs or not.

Generally used for:

1. Closing Files
2. Closing Database Connections
3. Releasing Resources

----------------------------------------------------------
Syntax:
----------------------------------------------------------

final int number = 100;

----------------------------------------------------------

try {

    // Risky Code

}

catch(Exception exception) {

    // Handle Exception

}

finally {

    // Cleanup Code

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Declare a final Variable.
2. Create try Block.
3. Generate Exception.
4. Handle Exception.
5. Execute finally Block.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
final:
------
1. Constants
2. Security Restrictions
3. Immutable Design

finally:
--------
1. File Handling
2. Database Connectivity
3. Resource Cleanup

*/

public class ex22 {

    public static void main(String[] args) {

        // final Variable
        final int number = 100;

        // Start Message
        System.out.println(
                "Program Started");

        try {

            // Display final Variable
            System.out.println(
                    "Final Number : "
                            + number);

            // Generate Exception
            int result = 10 / 0;

            System.out.println(result);
        }

        // Handle Exception
        catch (ArithmeticException exception) {

            // Display Error Message
            System.out.println(
                    "Cannot Divide By Zero");
        }

        // finally Block
        finally {

            // Always Executes
            System.out.println(
                    "Finally Block Executed");
        }

        // Program Continues
        System.out.println(
                "Program Ended Successfully");

        /*
        Output:

        Program Started

        Final Number : 100

        Cannot Divide By Zero

        Finally Block Executed

        Program Ended Successfully

        */
    }
}