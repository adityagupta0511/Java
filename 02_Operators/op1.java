// ---------------- Arithmetic Operators in Java ----------------

/*

Definition:
-----------
Arithmetic Operators are used to perform mathematical calculations
such as addition, subtraction, multiplication, division, and modulus.

Arithmetic Operators:
---------------------
+   Addition
-   Subtraction
*   Multiplication
/   Division
%   Modulus (Remainder)

Syntax:
-------
operand1 operator operand2

Example:
--------
a + b
a - b
a * b
a / b
a % b

*/

public class op1 {

    public static void main(String[] args) {

        // Integer Arithmetic Operations
        
        int a = 19;
        int b = 5;

        System.out.println("Value of a = " + a);
        System.out.println("Value of b = " + b);
        System.out.println();

        // Addition
        System.out.println("Addition (a + b) = " + (a + b));
        // Subtraction
        System.out.println("Subtraction (a - b) = " + (a - b));
        // Multiplication
        System.out.println("Multiplication (a * b) = " + (a * b));
        // Division
        System.out.println("Division (a / b) = " + (a / b));
        // Modulus
        System.out.println("Modulus (a % b) = " + (a % b));
        System.out.println();

        // Floating Point Division
        
        double x = 10.0;
        double y = 3.0;

        System.out.println("Value of x = " + x);
        System.out.println("Value of y = " + y);

        System.out.println("Floating Division (x / y) = " + (x / y));
        System.out.println();

        // String Concatenation using +

        String message = "Hello";
        System.out.println(message + " World");

        // Addition happens first because of brackets
        System.out.println("Sum = " + (5 + 3));
        // Concatenation happens from left to right
        System.out.println("Sum = " + 5 + 3);
        System.out.println();
   
    }
}