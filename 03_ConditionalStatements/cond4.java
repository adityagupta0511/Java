// ---------------- Nested if-else Statement in Java ----------------

/*

Definition:
-----------
A Nested if-else statement is an if-else statement
inside another if or else block.

It is used when a condition depends onanother condition.

In simple words:
"An if statement inside another if statement
is called Nested if."

Syntax:
-------

if (condition1) {

    if (condition2) {

        // code

    } else {

        // code
    }

} else {

    // code
}

Working:
--------

1. Outer condition is checked first.
2. If outer condition is true,
   inner condition is checked.
3. Based on inner condition,
   the appropriate block executes.
4. If outer condition is false,
   outer else block executes.

*/

public class cond4 {

    public static void main(String[] args) {

        // Example 1 : Find Largest of Three Numbers

        int a = 10;
        int b = 30;
        int c = 20;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);

        if (a > b) {

            if (a > c) {
                System.out.println("Largest Number = " + a);

            } else {
                System.out.println("Largest Number = " + c);
            }

        } else {

            if (b > c) {
                System.out.println("Largest Number = " + b);

            } else {
                System.out.println("Largest Number = " + c);
            }
        }
        System.out.println();



        // Example 2 : Loan Eligibility Check

        int age = 25;
        double salary = 40000;
        int creditScore = 750;

        System.out.println("Age = " + age);
        System.out.println("Salary = " + salary);
        System.out.println("Credit Score = " + creditScore);

        if (age >= 21) {

            if (salary >= 30000) {

                if (creditScore >= 700) {
                    System.out.println("Loan Approved");

                } else {
                    System.out.println("Poor Credit Score");
                }

            } else {
                System.out.println("Insufficient Salary");
            }

        } else {
            System.out.println("Age Requirement Not Met");
        }
        System.out.println();



        // Example 3 : Student Eligibility

        int marks = 80;
        boolean attendance = true;

        System.out.println("Marks = " + marks);
        System.out.println("Attendance = " + attendance);

        if (marks >= 75) {

            if (attendance) {
                System.out.println("Eligible for Scholarship");

            } else {
                System.out.println("Attendance Requirement Not Met");
            }

        } else {
            System.out.println("Marks Requirement Not Met");
        }
        System.out.println();

        

        // Example 4 : Login Verification

        String username = "admin";
        String password = "1234";

        if (username.equals("admin")) {

            if (password.equals("1234")) {
                System.out.println("Login Successful");

            } else {
                System.out.println("Incorrect Password");
            }

        } else {
            System.out.println("Invalid Username");
        }
    }
}