// ---------------- Sum of Odd and Even Numbers in Java ----------------

/*

Definition:
-----------
This program calculates the sum of all odd numbers
and even numbers between 0 and N.

Even Number:
------------
A number that is completely divisible by 2.

Formula:
--------
number % 2 == 0

Examples:
---------
0, 2, 4, 6, 8, 10, ...

Odd Number:
-----------
A number that is not completely divisible by 2.

Formula:
--------
number % 2 != 0

Examples:
---------
1, 3, 5, 7, 9, ...

Example:
--------
Input:
N = 10

Even Numbers:
0 2 4 6 8 10

Odd Numbers:
1 3 5 7 9

Even Sum = 30
Odd Sum = 25

Logic:
------

1. Take value of N from user.
2. Initialize evenSum and oddSum to 0.
3. Traverse numbers from 0 to N.
4. Check whether the number is even or odd.
5. Add even numbers to evenSum.
6. Add odd numbers to oddSum.
7. Display both sums.

*/

import java.util.Scanner;

public class math7 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Input from User
        System.out.print("Enter Value of N: ");
        int n = sc.nextInt();

        // Variables to Store Sums
        int evenSum = 0;
        int oddSum = 0;

        System.out.println("Even Numbers:");

        // Print Even Numbers
        for (int i = 0; i <= n; i++) {

            if (i % 2 == 0) {
                System.out.print(i + " ");
                evenSum = evenSum + i;
            }
        }
        System.out.println();

        System.out.println();
        
        System.out.println("Odd Numbers:");
        // Print Odd Numbers
        for (int i = 0; i <= n; i++) {

            if (i % 2 != 0) {
                System.out.print(i + " ");
                oddSum = oddSum + i;
            }
        }
        System.out.println();

        System.out.println();
        
        // Display Results
        System.out.println("Sum of Even Numbers = " + evenSum);
        System.out.println("Sum of Odd Numbers = " + oddSum);

        // Close Scanner
        sc.close();
    }
}