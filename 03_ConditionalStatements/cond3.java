// ---------------- if-else-if Ladder in Java ----------------

/*

Definition:
-----------
The if-else-if ladder is used when there are multiple conditions to check.

The conditions are checked from top to bottom.

As soon as one condition becomes true, its block executes 
and the remaining conditions are skipped.

If none of the conditions are true, the else block executes.

Syntax:
-------

if (condition1) {
    // block 1

} else if (condition2) {
    // block 2

} else if (condition3) {
    // block 3

} else {
    // default block

}

Working:
--------
1. Check condition1.
2. If true, execute block1 and stop.
3. Otherwise check condition2.
4. Continue checking until a condition becomes true.
5. If no condition is true, execute else block.

*/

public class cond3 {

    public static void main(String[] args) {

        // Example 1 : Grade System

        int marks = 72;
        System.out.println("Marks = " + marks);

        if (marks >= 90) {
            System.out.println("Grade : A+ (Outstanding)");

        } else if (marks >= 80) {
            System.out.println("Grade : A (Excellent)");

        } else if (marks >= 70) {
            System.out.println("Grade : B (Good)");

        } else if (marks >= 60) {
            System.out.println("Grade : C (Average)");

        } else if (marks >= 35) {
            System.out.println("Grade : D (Pass)");

        } else {
            System.out.println("Grade : F (Fail)");
        }
        System.out.println();



        // Example 2 : BMI Classification

        double bmi = 22.5;
        System.out.println("BMI = " + bmi);

        if (bmi < 18.5) {
            System.out.println("Underweight");

        } else if (bmi < 25.0) {
            System.out.println("Normal Weight");

        } else if (bmi < 30.0) {
            System.out.println("Overweight");

        } else {
            System.out.println("Obese");
        }
        System.out.println();



        // Example 3 : Day Number

        int day = 3;
        System.out.println("Day Number = " + day);

        if (day == 1) {
            System.out.println("Monday");

        } else if (day == 2) {
            System.out.println("Tuesday");

        } else if (day == 3) {
            System.out.println("Wednesday");

        } else if (day == 4) {
            System.out.println("Thursday");

        } else if (day == 5) {
            System.out.println("Friday");

        } else if (day == 6) {
            System.out.println("Saturday");

        } else if (day == 7) {
            System.out.println("Sunday");

        } else {
            System.out.println("Invalid Day Number");
        }
        System.out.println();



        // Example 4 : Largest Number

        int a = 15;
        int b = 30;
        int c = 20;
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);

        if (a > b && a > c) {
            System.out.println("a is Largest");

        } else if (b > a && b > c) {
            System.out.println("b is Largest");

        } else {
            System.out.println("c is Largest");
        }
        System.out.println();

        

        // Example 5 : Temperature Check

        int temperature = 35;
        System.out.println("Temperature = " + temperature);

        if (temperature >= 40) {
            System.out.println("Very Hot");

        } else if (temperature >= 30) {
            System.out.println("Hot");

        } else if (temperature >= 20) {
            System.out.println("Pleasant");

        } else if (temperature >= 10) {
            System.out.println("Cold");

        } else {
            System.out.println("Very Cold");
        }
    }
}