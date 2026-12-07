// ---------------- Count Digits in a Number in Java ----------------

/*

Definition:
-----------
This program counts the total number of digits present in a given number.

Examples:
---------
12345  → 5 Digits
987    → 3 Digits
7      → 1 Digit
0      → 1 Digit

Logic:
------
1. Take a number as input.
2. Divide the number by 10 repeatedly.
3. Count how many times division occurs.
4. When the number becomes 0,
   the count represents the total digits.

Important:
----------
Every division by 10 removes
the last digit of a number.

Example:

12345 / 10 = 1234
1234  / 10 = 123
123   / 10 = 12
12    / 10 = 1
1     / 10 = 0

Total divisions = 5
Therefore digits = 5

*/

import java.util.Scanner;

public class math17 {

    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Number Input
        System.out.print("Enter a Number: ");
        int num = sc.nextInt();

        // Store Original Number
        int originalNum = num;

        // Variable to Count Digits
        int digitCount = 0;

        // Special Case for Zero
        if (num == 0) {
            digitCount = 1;

        } else {

            // Convert Negative Number to Positive
            if (num < 0) {
                num = -num;
            }

            // Count Digits
            while (num > 0) {
                num = num / 10;
                digitCount++;
            }
        }

        // Display Result
        System.out.println("Total Digits in " + originalNum + " = "+ digitCount);

        // Close Scanner
        sc.close();
    }
}


