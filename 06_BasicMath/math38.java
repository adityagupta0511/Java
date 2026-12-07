// ---------------- Armstrong Number in Java ----------------

/*

Definition:
-----------
An Armstrong Number is a number whose sum of
the cubes of its digits is equal to the number itself.

Formula:
--------
For a 3-digit number:

Armstrong Number
if
(digit1³ + digit2³ + digit3³) = Original Number

Examples:
----------

153
1³ + 5³ + 3³ = 1 + 125 + 27 = 153

Therefore,
153 is an Armstrong Number.

Other Armstrong Numbers:
0
1
153
370
371
407

Logic:
------
Step 1: Store the original number.
Step 2: Extract each digit using % 10.
Step 3: Find cube of each digit.
Step 4: Add cubes to sum.
Step 5: Compare sum with original number.
If equal:
    Armstrong Number
Otherwise:
    Not Armstrong Number

*/

import java.util.Scanner;

public class math38 {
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

        // Calculate Armstrong Sum
        while (num > 0) {

            // Extract Last Digit
            int digit = num % 10;

            // Add Cube of Digit
            sum = sum + (digit * digit * digit);

            // Remove Last Digit
            num = num / 10;
        }
        System.out.println();

        System.out.println("Original Number = " + originalNum);
        System.out.println("Armstrong Sum   = " + sum);

        // Check Armstrong Condition
        if (originalNum == sum) {
            System.out.println(originalNum + " is an Armstrong Number");

        } else {
            System.out.println(originalNum + " is Not an Armstrong Number");
        }

        // Close Scanner
        sc.close();
    }
}