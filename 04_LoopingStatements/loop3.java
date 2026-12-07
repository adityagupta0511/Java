// ---------------- for Loop in Java ----------------

/*

Definition:
-----------
A for loop is an entry-controlled loop used when
the number of iterations is known in advance.

It combines initialization, condition, and update
in a single statement.

Syntax:
-------

for(initialization; condition; update) {

    // loop body
}

Working:
--------

1. Initialization executes once.
2. Condition is checked.
3. If condition is true,
   loop body executes.
4. Update statement executes.
5. Control returns to the condition.
6. Loop continues until condition becomes false.

*/

public class loop3 {

    public static void main(String[] args) {

        // Example 1 : Print Numbers from 1 to 5

        System.out.println("Numbers from 1 to 5:");

        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        System.out.println();



        // Example 2 : Print Numbers in Reverse Order

        System.out.println("Numbers from 5 to 1:");

        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println();



        // Example 3 : Sum of Numbers from 1 to 10

        int sum = 0;

        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("Sum of Numbers from 1 to 10 = " + sum);

        System.out.println();



        // Example 4 : Multiplication Table of 5

        System.out.println("Table of 5:");

        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
        }

        System.out.println();



        // Example 5 : Even Numbers from 1 to 20

        System.out.println("Even Numbers:");

        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.println();



        // Example 6 : Factorial of a Number

        int n = 5;
        long factorial = 1;

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println("Factorial of " + n + " = " + factorial);

        System.out.println();



        // Example 7 : Print Odd Numbers from 1 to 10

        System.out.println("Odd Numbers:");

        for (int i = 1; i <= 10; i++) {

            if (i % 2 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println();

        

        // Example 8 : Square of Numbers

        System.out.println("Squares from 1 to 5:");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i + "² = " + (i * i));
        }
    }
}