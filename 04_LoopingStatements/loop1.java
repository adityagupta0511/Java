// ---------------- While Loop in Java ----------------

/*

Definition:
-----------
A while loop is an entry-controlled loop that executes
a block of code repeatedly as long as the condition is true. 

The condition is checked before each iteration.

If the condition is false initially,
the loop body will not execute even once.

Syntax:
-------

while (condition) {

    // loop body

    // update statement
}

Working:
--------

1. Condition is checked.
2. If condition is true,
   loop body executes.
3. Update statement changes the loop variable.
4. Control goes back to the condition.
5. Loop continues until condition becomes false.

*/

public class loop1 {

    public static void main(String[] args) {

        // Example 1 : Print Numbers from 1 to 5

        int i = 1;
        System.out.println("Numbers from 1 to 5:");

        while (i <= 5) {

            System.out.print(i + " ");
            i++;
        }
        System.out.println();

        System.out.println();



        // Example 2 : Sum of Numbers from 1 to 100

        int sum = 0;
        int n = 1;

        while (n <= 100) {

            sum += n;
            n++;
        }
        System.out.println("Sum of Numbers from 1 to 100 = " + sum);

        System.out.println();



        // Example 3 : Reverse a Number

        int num = 12345;
        int reverse = 0;
        System.out.println("Original Number = " + num);

        while (num != 0) {

            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        System.out.println("Reversed Number = " + reverse);

        System.out.println();



        // Example 4 : Countdown

        int count = 5;
        System.out.println("Countdown:");

        while (count > 0) {

            System.out.print(count + " ");
            count--;
        }
        System.out.println("Go!");

        System.out.println();



        // Example 5 : Print Even Numbers from 2 to 10

        int even = 2;
        System.out.println("Even Numbers:");

        while (even <= 10) {

            System.out.print(even + " ");
            even += 2;
        }
        System.out.println();

        System.out.println();

        

        // Example 6 : Infinite Loop with break

        int x = 0;
        System.out.println("Infinite Loop Example:");

        while (true) {

            System.out.print(x + " ");
            x++;

            if (x == 5) {
                break;
            }
        }
        System.out.println();
    }
}