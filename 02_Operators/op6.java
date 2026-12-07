// ---------------- Ternary Operator in Java ----------------

/*

Definition:
-----------
The Ternary Operator is a shorthand way of writing
simple if-else conditions.

It is the only operator in Java that takes three operands.

Ternary Operator:
-----------------
? :

Syntax:
-------
condition ? value_if_true : value_if_false;

Working:
--------
1. Condition is evaluated first.
2. If condition is true,
   value before ':' is returned.
3. If condition is false,
   value after ':' is returned.

Examples:
---------

(age >= 18) ? "Adult" : "Minor"
(num % 2 == 0) ? "Even" : "Odd"
(a > b) ? a : b

*/

public class op6 {

    public static void main(String[] args) {

        // Find Maximum Number

        int a = 10;
        int b = 20;

        int max = (a > b) ? a : b;
        System.out.println("Value of a = " + a);
        System.out.println("Value of b = " + b);

        System.out.println("Maximum Number = " + max);
        System.out.println();

        // Check Even or Odd

        int num = 17;
        String result =
                (num % 2 == 0) ? "Even" : "Odd";

        System.out.println(num + " is " + result);
        System.out.println();

        // Check Pass or Fail

        int marks = 45;
        String status =
                (marks >= 35) ? "Pass" : "Fail";

        System.out.println("Marks = " + marks);
        System.out.println("Status = " + status);
        System.out.println();

        // Check Voting Eligibility

        int age = 20;
        String voter =
                (age >= 18) ? "Eligible" : "Not Eligible";

        System.out.println("Age = " + age);
        System.out.println("Voting Status = " + voter);
        System.out.println();

        // Find Smaller Number

        int x = 50;
        int y = 30;

        int min = (x < y) ? x : y;
        System.out.println("Value of x = " + x);
        System.out.println("Value of y = " + y);
        System.out.println("Smaller Number = " + min);
        System.out.println();

        // Nested Ternary Operator

        int score = 85;
        String grade =
                (score >= 90) ? "A" :
                (score >= 80) ? "B" :
                (score >= 70) ? "C" :
                (score >= 60) ? "D" : "F";

        System.out.println("Score = " + score);
        System.out.println("Grade = " + grade);
    }
}