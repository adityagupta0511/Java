// ---------------- do-while Loop in Java ----------------

/*

Definition:
-----------
A do-while loop is an exit-controlled loop that executes
the loop body first and then checks the condition.

This means the loop body executes at least one time,
even if the condition is false.

Syntax:
-------

do {

    // loop body

} while (condition);

Working:
--------

1. Execute the loop body.
2. Check the condition.
3. If condition is true,
   execute the loop body again.
4. If condition is false,
   terminate the loop.

Important:
----------
Unlike the while loop,
the do-while loop executes at least once.

*/

public class loop2 {

    public static void main(String[] args) {

        // Example 1 : Print Numbers from 1 to 5

        int i = 1;
        System.out.println("Numbers from 1 to 5:");

        do {

            System.out.print(i + " ");
            i++;

        } while (i <= 5);
        System.out.println();

        System.out.println();



        // Example 2 : Loop Executes At Least Once

        int x = 10;
        System.out.println("Value of x = " + x);

        do {
            System.out.println("This block executes once.");

        } while (x < 5);
        System.out.println();



        // Example 3 : Countdown

        int count = 5;
        System.out.println("Countdown:");

        do {

            System.out.print(count + " ");
            count--;

        } while (count > 0);
        System.out.println("Go!");

        System.out.println();



        // Example 4 : Print Even Numbers

        int even = 2;
        System.out.println("Even Numbers from 2 to 10:");

        do {

            System.out.print(even + " ");
            even += 2;

        } while (even <= 10);
        System.out.println();

        System.out.println();



        // Example 5 : Sum of Numbers from 1 to 5

        int num = 1;
        int sum = 0;

        do {

            sum += num;
            num++;

        } while (num <= 5);
        System.out.println("Sum of Numbers from 1 to 5 = " + sum);

        System.out.println();


        
        // Example 6 : Reverse a Number

        int number = 1234;
        int reverse = 0;
        System.out.println("Original Number = " + number);

        do {

            int digit = number % 10;
            reverse = reverse * 10 + digit;
            number /= 10;

        } while (number != 0);
        System.out.println("Reversed Number = " + reverse);
    }
}