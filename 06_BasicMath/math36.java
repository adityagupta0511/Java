// ---------------- Sum of Digits in Java ----------------

/*

Definition:
-----------
This program calculates the sum of all digits present in a number.

Example:
--------
Input:
1234

Calculation:
1 + 2 + 3 + 4

Output:
10

Logic:
------
Step 1: Extract the last digit using:
number % 10

Step 2: Add the digit to the sum.
sum = sum + digit

Step 3: Remove the last digit using:
number = number / 10

Step 4:
Repeat until the number becomes 0.

*/

import java.util.Scanner;

public class math36 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Number Input
        System.out.print("Enter a Number: ");
        int num = sc.nextInt();

        // Store Original Number
        int originalNum = num;

        // Variable to Store Sum
        int sum = 0;

        // Calculate Sum of Digits
        while (num > 0) {

            // Extract Last Digit
            int digit = num % 10;

            // Add Digit to Sum
            sum = sum + digit;

            // Remove Last Digit
            num = num / 10;
        }
        System.out.println();

        // Display Result
        System.out.println("Sum of Digits of "+ originalNum+ " = "+ sum);

        // Close Scanner
        sc.close();
    }
}