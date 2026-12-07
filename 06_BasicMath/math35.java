// ---------------- Reverse a Number in Java ----------------

/*

Definition:
-----------
This program reverses the digits of a given number.

Example:
--------
Input:
12345

Output:
54321

Logic:
------
Step 1: Get the last digit using: number % 10
Step 2: Add the digit to the reverse number.
reverse = reverse * 10 + digit

Step 3: Remove the last digit.
number = number / 10

Step 4: Repeat until number becomes 0.

Example:
--------
12345
Last Digit = 5
Reverse = 5

1234
Last Digit = 4
Reverse = 54

Continue until all digits are processed.

*/

import java.util.Scanner;

public class math35 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Number Input
        System.out.print("Enter a Number: ");
        int num = sc.nextInt();

        // Store Original Number
        int originalNum = num;

        // Variable to Store Reverse Number
        int reverse = 0;

        // Reverse the Number
        while (num > 0) {

            // Extract Last Digit
            int lastDigit = num % 10;

            // Add Digit to Reverse Number
            reverse = reverse * 10 + lastDigit;

            // Remove Last Digit
            num = num / 10;
        }

        // Display Result
        System.out.println("Reverse of "+ originalNum + " = "+ reverse);

        // Close Scanner
        sc.close();
    }
}