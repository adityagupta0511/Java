// ---------------- Relational Operators in Java ----------------

/*

Definition:
-----------
Relational Operators are used to compare two values or expressions.

The result of a relational operation is always:
1. true
2. false

Relational Operators:
---------------------
==   Equal To
!=   Not Equal To
>    Greater Than
<    Less Than
>=   Greater Than or Equal To
<=   Less Than or Equal To

Syntax:
-------
operand1 relational_operator operand2

Examples:
---------
a == b
a != b
a > b
a < b
a >= b
a <= b

*/

public class op2 {

    public static void main(String[] args) {

        // Relational Operator Examples

        int a = 10;
        int b = 20;
        int c = 10;

        System.out.println("Value of a = " + a);
        System.out.println("Value of b = " + b);
        System.out.println("Value of c = " + c);

        System.out.println();

        // Equal To (==)
        System.out.println("a == c : " + (a == c));

        // Not Equal To (!=)
        System.out.println("a != b : " + (a != b));

        // Greater Than (>)
        System.out.println("a > b : " + (a > b));

        // Less Than (<)
        System.out.println("a < b : " + (a < b));

        // Greater Than or Equal To (>=)
        System.out.println("a >= c : " + (a >= c));

        // Less Than or Equal To (<=)
        System.out.println("a <= b : " + (a <= b));

        System.out.println();
        
        // Common Mistake : == vs =

        /*
        
        =  -> Assignment Operator
             Used to assign value

             Example:
             a = 10;

        == -> Comparison Operator
             Used to compare values

             Example:
             a == 10

        */

        System.out.println("Comparison (a == 10) : " + (a == 10));
    }
}