// ---------------- Increment and Decrement Operators in Java ----------------

/*

Definition:
-----------
Increment and Decrement Operators are special operators used to
increase or decrease the value of a variable by 1.

Increment Operator:
-------------------
++   Increases the value by 1

Decrement Operator:
-------------------
--   Decreases the value by 1

Types:
------
1. Pre-Increment  (++a)
2. Post-Increment (a++)
3. Pre-Decrement  (--a)
4. Post-Decrement (a--)

Syntax:
-------
++variable;     // Pre-Increment
variable++;     // Post-Increment
--variable;     // Pre-Decrement
variable--;     // Post-Decrement

*/

public class op4 {

    public static void main(String[] args) {

        // Pre-Increment

        int a = 5;
        System.out.println("Initial value of a = " + a);

        int result1 = ++a;
        System.out.println("After ++a");
        System.out.println("Value of a = " + a);
        System.out.println("Result = " + result1);
        System.out.println();

        // Post-Increment

        int b = 5;
        System.out.println("Initial value of b = " + b);

        int result2 = b++;
        System.out.println("After b++");
        System.out.println("Value of b = " + b);
        System.out.println("Result = " + result2);
        System.out.println();

        // Pre-Decrement

        int c = 10;
        System.out.println("Initial value of c = " + c);

        int result3 = --c;
        System.out.println("After --c");
        System.out.println("Value of c = " + c);
        System.out.println("Result = " + result3);
        System.out.println();

        // Post-Decrement

        int d = 10;
        System.out.println("Initial value of d = " + d);

        int result4 = d--;
        System.out.println("After d--");
        System.out.println("Value of d = " + d);
        System.out.println("Result = " + result4);
        System.out.println();

    }
}