// ---------------- Check Prime Number in Java ----------------

/*

Definition:
-----------
A Prime Number is a number that has exactly two factors:

1. 1
2. The Number Itself

Examples:
----------
2  -> Prime
3  -> Prime
5  -> Prime
7  -> Prime
11 -> Prime
4  -> Not Prime
6  -> Not Prime
9  -> Not Prime

Prime Numbers:
--------------
2, 3, 5, 7, 11, 13, 17, 19, ...

Logic:
------
Step 1: Numbers less than or equal to 1 are not prime.
Step 2: Check divisibility from 2 to √number.
Step 3: If any number divides completely, the number is not prime.
Step 4: Otherwise, the number is prime.

*/

import java.util.Scanner;

public class math40 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Number Input
        System.out.print("Enter a Number: ");
        int number = sc.nextInt();

        // Variable to Store Prime Status
        boolean isPrime = true;

        // Numbers <= 1 are Not Prime
        if (number <= 1) {
            isPrime = false;

        } else {

            // Check Factors from 2 to √number
            for (int i = 2; i <= Math.sqrt(number); i++) {

                // Divisible Means Not Prime
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Display Result
        if (isPrime) {
            System.out.println(number + " is a PRIME Number.");

        } else {
            System.out.println(number + " is NOT a Prime Number.");
        }

        // Close Scanner
        sc.close();
    }
}