// ---------------- Assignment Operators in Java ----------------

/*

Definition:
-----------
Assignment Operators are used to assign values to variables.

The basic assignment operator is:
=   Assignment Operator

It assigns the value on the right side to the variable on the left side.

Assignment Operators:
---------------------

=    Simple Assignment
+=   Add and Assign
-=   Subtract and Assign
*=   Multiply and Assign
/=   Divide and Assign
%=   Modulus and Assign

Syntax:
-------

variable = value;
variable += value;
variable -= value;
variable *= value;
variable /= value;
variable %= value;

Examples:
---------

a = 10;
a += 5;    // a = a + 5
a -= 3;    // a = a - 3
a *= 2;    // a = a * 2
a /= 4;    // a = a / 4
a %= 4;    // a = a % 4

*/

public class op5 {

    public static void main(String[] args) {

        // Simple Assignment Operator (=)

        int a = 10;
        System.out.println("Initial Value of a = " + a);
        System.out.println();

        // Add and Assign (+=)

        a += 5;
        System.out.println("After a += 5");
        System.out.println("Value of a = " + a);
        System.out.println();

        // Subtract and Assign (-=)

        a -= 3;
        System.out.println("After a -= 3");
        System.out.println("Value of a = " + a);
        System.out.println();

        // Multiply and Assign (*=)

        a *= 2;
        System.out.println("After a *= 2");
        System.out.println("Value of a = " + a);
        System.out.println();

        // Divide and Assign (/=)

        a /= 4;
        System.out.println("After a /= 4");
        System.out.println("Value of a = " + a);
        System.out.println();

        // Modulus and Assign (%=)

        a %= 4;
        System.out.println("After a %= 4");
        System.out.println("Value of a = " + a);
        System.out.println();

        // Chained Assignment

        int x;
        int y;
        int z;

        x = y = z = 100;
        System.out.println("After Chained Assignment");

        System.out.println("Value of x = " + x);
        System.out.println("Value of y = " + y);
        System.out.println("Value of z = " + z);
        System.out.println();

    }
}