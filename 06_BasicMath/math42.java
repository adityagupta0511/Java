// ---------------- Prime Numbers Between Two Numbers ----------------

/*

Definition:
-----------
This program prints all Prime Numbers
between two numbers entered by the user.

Prime Number:
-------------
A Prime Number has exactly two factors:

1. 1
2. Itself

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

Logic:
------
Step 1: Take starting number and ending number.
Step 2: Check every number in the range.
Step 3: For each number, check whether it is prime.
Step 4: If prime, print it.

*/

import java.util.Scanner;

public class math42 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Starting Number Input
        System.out.print("Enter Starting Number: ");
        int start = sc.nextInt();

        // Take Ending Number Input
        System.out.print("Enter Ending Number: ");
        int end = sc.nextInt();

        System.out.println("Prime Numbers Between "+ start + " and " + end + " are:");

        // Check Every Number in Range
        for (int num = start; num <= end; num++) {

            // Assume Number is Prime
            boolean isPrime = true;

            // Numbers <= 1 are Not Prime
            if (num <= 1) {
                isPrime = false;

            } else {

                // Check Factors from 2 to √num
                for (int i = 2; i <= Math.sqrt(num); i++) {

                    // Factor Found
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            // Print Prime Number
            if (isPrime) {
                System.out.print(num + " ");
            }
        }

        // Close Scanner
        sc.close();
    }
}