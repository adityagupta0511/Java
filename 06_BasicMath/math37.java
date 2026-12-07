// ---------------- Palindrome Number in Java ----------------

/*

Definition:
-----------
A Palindrome Number is a number that remains
the same when its digits are reversed.

In simple words:
Original Number = Reversed Number

Examples:
----------
121   -> Palindrome
1331  -> Palindrome
1221  -> Palindrome
123   -> Not Palindrome
1234  -> Not Palindrome

Logic:
------
Step 1: Store the original number.
Step 2: Reverse the number.
Step 3: Compare
Original Number == Reversed Number

Step 4:
If both are equal
      Palindrome Number

Otherwise
      Not Palindrome Number

*/

import java.util.Scanner;

public class math37 {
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
            int digit = num % 10;

            // Build Reverse Number
            reverse = reverse * 10 + digit;

            // Remove Last Digit
            num = num / 10;
        }

        // Display Reverse Number
        System.out.println("Original Number = " + originalNum);
        System.out.println("Reverse Number  = " + reverse);

        // Check Palindrome
        if (originalNum == reverse) {
            System.out.println(originalNum + " is a Palindrome Number");

        } else {
            System.out.println(originalNum + " is Not a Palindrome Number");
        }

        // Close Scanner
        sc.close();
    }
}