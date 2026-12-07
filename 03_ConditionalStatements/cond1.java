// ---------------- If Statement in Java ----------------

/*

Definition:
-----------
The if statement is a decision-making statement used
to execute a block of code only when a condition is true.

If the condition is false, the block of code is skipped.

Syntax:
-------
if (condition) {

    // code to execute
}

Working:
--------
1. Condition is evaluated.
2. If condition is true,
   code inside the if block executes.
3. If condition is false,
   code inside the if block is skipped.

Examples:
---------
if (age >= 18)
if (marks >= 35)
if (num == 0)

*/

public class cond1 {

    public static void main(String[] args) {

        // Example 1 : Check Age

        int age = 20;
        System.out.println("Age = " + age);

        if (age >= 18) {
            System.out.println("You are an Adult.");
        }
        System.out.println();



        // Example 2 : Check Number

        int number = 10;
        System.out.println("Number = " + number);

        if (number > 5) {
            System.out.println("Number is greater than 5.");
        }
        System.out.println();



        // Example 3 : Check Marks

        int marks = 85;
        System.out.println("Marks = " + marks);

        if (marks >= 75) {
            System.out.println("Excellent Performance.");
        }
        System.out.println();



        // Example 4 : Using Relational Operator

        int a = 10;
        int b = 20;
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        if (a < b) {
            System.out.println("a is smaller than b.");
        }
        System.out.println();



        // Example 5 : Using Logical Operator

        int score = 80;
        boolean attendance = true;
        System.out.println("Score = " + score);
        System.out.println("Attendance = " + attendance);

        if (score >= 75 && attendance) {
            System.out.println("Eligible for Exam.");
        }
        System.out.println();



        // Example 6 : Check Zero

        int num = 0;
        System.out.println("num = " + num);

        if (num == 0) {
            System.out.println("Number is Zero.");
        }
        System.out.println();

        

        // Example 7 : Single Statement if

        int x = 15;
        if (x > 10)
            System.out.println("x is greater than 10.");

        /*
        
        Note:
        -----
        Curly braces {} can be omitted if there is
        only one statement.

        However, using braces is considered
        a good programming practice.
        
        */
    }
}