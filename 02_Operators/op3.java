// ---------------- Logical Operators in Java ----------------

/*

Definition:
-----------
Logical Operators are used to combine or modify conditions.

The result of a logical operation is always:
1. true
2. false

Logical Operators:
------------------
&&   Logical AND
||   Logical OR
!    Logical NOT

Rules:
------

1. Logical AND (&&)
   Returns true only if BOTH conditions are true.

   true  && true  = true
   true  && false = false
   false && true  = false
   false && false = false

2. Logical OR (||)
   Returns true if AT LEAST ONE condition is true.

   true  || true  = true
   true  || false = true
   false || true  = true
   false || false = false

3. Logical NOT (!)
   Reverses the result.

   !true  = false
   !false = true

Syntax:
-------

condition1 && condition2

condition1 || condition2

!condition

Examples:
---------

age >= 18 && hasID

age < 18 || hasID

!isRaining

*/

public class op3 {

    public static void main(String[] args) {

        // Variable Declaration

        int age = 20;
        boolean hasID = true;
        int marks = 85;

        System.out.println("Age = " + age);
        System.out.println("Has ID = " + hasID);
        System.out.println("Marks = " + marks);

        System.out.println();

        // Logical AND (&&)

        System.out.println("age >= 18 && hasID : "
                + (age >= 18 && hasID));

        System.out.println("age >= 18 && !hasID : "
                + (age >= 18 && !hasID));

        System.out.println();

        // Logical OR (||)

        System.out.println("age < 18 || hasID : "
                + (age < 18 || hasID));

        System.out.println("age < 18 || !hasID : "
                + (age < 18 || !hasID));

        System.out.println();

        // Logical NOT (!)

        boolean isRaining = false;

        System.out.println("isRaining = " + isRaining);

        System.out.println("!isRaining = "
                + (!isRaining));

        System.out.println();

        // Combined Logical Expression

        boolean eligible =
                (age >= 18) &&
                (marks >= 60) &&
                hasID;

        System.out.println("Eligible = "
                + eligible);

        System.out.println();

        // Short-Circuit Evaluation

        int x = 0;

        System.out.println("Value of x = " + x);

        // First condition is false,
        // so second condition is not checked

        System.out.println(
                "x != 0 && (10 / x > 1) : "
                + (x != 0 && (10 / x > 1))
        );
    }
}