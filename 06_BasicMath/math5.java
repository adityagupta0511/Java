// ---------------- Print Odd Numbers Between 1 to N in Java ----------------

/*

Definition:
-----------
This program prints all odd numbers from 1 to N.

Odd Number:
-----------
A number that is not completely divisible by 2.

Formula:
--------
number % 2 != 0

Examples of Odd Numbers:
------------------------
1, 3, 5, 7, 9, 11, ...

Example:
--------
Input:
N = 10

Output:
1 3 5 7 9

Logic:
------
1. Take value of N from user.
2. Run a loop from 1 to N.
3. Check whether the number is odd.
4. If odd, print the number.
5. Continue until N is reached.

*/

import java.util.Scanner;

public class math5 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Input from User
        System.out.print("Enter Value of N: ");
        int n = sc.nextInt();

        // Display Heading
        System.out.println("Odd Numbers Between 1 and " + n + ":");

        // Print Odd Numbers
        for (int i = 1; i <= n; i++) {

            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }

        // Close Scanner
        sc.close();
    }
}