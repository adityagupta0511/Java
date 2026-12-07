// ---------------- Find Factorial of a Number in Java ----------------

/*

Definition:
-----------
Factorial of a positive integer is the product of 
all positive integers from 1 to that number.

Factorial is represented by (!).

Formula:
--------
n! = n × (n-1) × (n-2) × ... × 2 × 1

Examples:
---------
5! = 5 × 4 × 3 × 2 × 1 = 120
4! = 4 × 3 × 2 × 1 = 24
3! = 3 × 2 × 1 = 6

Special Cases:
--------------
0! = 1
1! = 1

Logic:
------
1. Take a number from the user.
2. Check if the number is negative.
3. If negative, factorial does not exist.
4. Otherwise multiply numbers from 1 to n.
5. Display the factorial.

*/

import java.util.Scanner;

public class math16 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Input from User
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();

        // Variable to Store Factorial
        long factorial = 1;

        // Check Negative Number
        if (n < 0) {
            System.out.println("Factorial does not exist for negative numbers.");

        } else {

            // Calculate Factorial
            for (int i = 1; i <= n; i++) {
                factorial = factorial * i;
            }

            // Display Result
            System.out.println("Factorial of " + n + " = " + factorial);
        }

        // Close Scanner
        sc.close();
    }
}