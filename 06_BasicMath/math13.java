// ---------------- Calculate Power of a Number in Java ----------------

/*

Definition:
-----------
This program calculates the power of a number.
Power means repeatedly multiplying a number by itself.

Formula:
--------
power = base ^ exponent

Example:
--------
Input:
Base     = 2
Exponent = 5

Calculation:
2 × 2 × 2 × 2 × 2
= 32

Output:
2^5 = 32

Logic:
------
1. Take base number as input.
2. Take exponent (power) as input.
3. Initialize result = 1.
4. Multiply result by base exponent times.
5. Display the final result.

*/

import java.util.Scanner;

public class math13 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Base Number Input
        System.out.print("Enter Base Number: ");
        int base = sc.nextInt();

        // Take Exponent Input
        System.out.print("Enter Exponent: ");
        int exponent = sc.nextInt();

        // Variable to Store Result
        int result = 1;

        // Calculate Power
        for (int i = 1; i <= exponent; i++) {
            result = result * base;
        }
        System.out.println();

        // Display Result
        System.out.println("Result: "+ base + "^" + exponent + " = " + result);

        // Close Scanner
        sc.close();
    }
}