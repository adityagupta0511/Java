// ---------------- Print Even Numbers Between 0 to N in Java ----------------

/*

Definition:
-----------
This program prints all even numbers from 0 to N.

Even Number:
------------
A number that is completely divisible by 2.

Formula:
--------
number % 2 == 0

Examples of Even Numbers:
-------------------------
0, 2, 4, 6, 8, 10, ...

Example:
--------
Input:
N = 10

Output:
0 2 4 6 8 10

Logic:
------
1. Take value of N from user.
2. Run a loop from 0 to N.
3. Check whether the number is even.
4. If even, print the number.
5. Continue until N is reached.

*/

import java.util.Scanner;

public class math6 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Input from User
        System.out.print("Enter Value of N: ");
        int n = sc.nextInt();

        // Display Heading
        System.out.println("Even Numbers Between 0 and " + n + ":");

        // Print Even Numbers
        for (int i = 0; i <= n; i++) {

            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }

        // Close Scanner
        sc.close();
    }
}