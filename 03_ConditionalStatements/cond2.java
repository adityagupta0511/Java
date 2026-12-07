// ---------------- if-else Statement in Java ----------------

/*

Definition:
-----------
The if-else statement is a decision-making statement
used when there are two possible outcomes.

If the condition is true, the if block executes.
If the condition is false, the else block executes.

Syntax:
-------

if (condition) {

    // true block

} else {

    // false block

}

Working:
--------

1. Condition is evaluated.
2. If condition is true,
   code inside the if block executes.
3. If condition is false,
   code inside the else block executes.
4. Only one block executes at a time.

*/

public class cond2 {

    public static void main(String[] args) {

        // Example 1 : Even or Odd Number

        int num = 17;
        System.out.println("Number = " + num);

        if (num % 2 == 0) {
            System.out.println(num + " is Even");

        } else {
            System.out.println(num + " is Odd");
        }
        System.out.println();



        // Example 2 : Pass or Fail

        int marks = 40;
        System.out.println("Marks = " + marks);

        if (marks >= 35) {
            System.out.println("Result : PASS");

        } else {
            System.out.println("Result : FAIL");
        }
        System.out.println();



        // Example 3 : Positive or Negative Number

        int n = -5;
        System.out.println("Value of n = " + n);

        if (n >= 0) {
            System.out.println("Positive Number");

        } else {
            System.out.println("Negative Number");
        }
        System.out.println();



        // Example 4 : Voting Eligibility

        int age = 16;
        System.out.println("Age = " + age);

        if (age >= 18) {
            System.out.println("Eligible to Vote");

        } else {
            System.out.println("Not Eligible to Vote");
        }
        System.out.println();



        // Example 5 : Compare Two Numbers

        int a = 20;
        int b = 10;
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        if (a > b) {
            System.out.println("a is Greater");

        } else {
            System.out.println("b is Greater");
        }
        System.out.println();

        

        // Example 6 : Check Divisibility

        int number = 15;
        System.out.println("Number = " + number);

        if (number % 5 == 0) {
            System.out.println("Divisible by 5");

        } else {
            System.out.println("Not Divisible by 5");
        }
    }
}