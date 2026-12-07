// ---------------- Check Perfect Number in Java ----------------

/*

Definition:
-----------
A Perfect Number is a number whose sum of all proper factors 
(excluding the number itself) is equal to the number.

Formula:
--------
Sum of Proper Factors = Number

Examples:
----------
6
Factors: 1, 2, 3
Sum: 1 + 2 + 3 = 6

Therefore:
6 is a Perfect Number

--------------------------------
28
Factors: 1, 2, 4, 7, 14
Sum: 1 + 2 + 4 + 7 + 14 = 28

Therefore:
28 is a Perfect Number

Logic:
------
Step 1: Take a number as input.
Step 2: Find all factors excluding the number itself.
Step 3: Add all factors.
Step 4: Compare factor sum with original number.
If equal:
    Perfect Number

Otherwise:
    Not Perfect Number

*/

import java.util.Scanner;

public class math41 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Number Input
        System.out.print("Enter a Number: ");
        int number = sc.nextInt();

        // Variable to Store Sum of Factors
        int sum = 0;

        // Find Factors and Calculate Sum
        for (int i = 1; i < number; i++) {

            // Check Factor
            if (number % i == 0) {
                sum = sum + i;
            }
        }

        System.out.println("Number = " + number);
        System.out.println("Sum of Factors = " + sum);

        // Check Perfect Number
        if (sum == number) {
            System.out.println(number + " is a PERFECT Number");

        } else {
            System.out.println(number + " is NOT a Perfect Number");
        }

        // Close Scanner
        sc.close();
    }
}