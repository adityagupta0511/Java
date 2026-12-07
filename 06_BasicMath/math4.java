// ---------------- Sum of First N Natural Numbers in Java ----------------

/*

Definition:
-----------
This program calculates the sum of the first N natural numbers.

Natural Numbers:
----------------
1, 2, 3, 4, 5, ...

Formula:
--------
Sum = sum + i

Example:
--------
Input:
N = 5

Calculation:
1 + 2 + 3 + 4 + 5 = 15

Output:
Sum = 15

Logic:
------
1. Take value of N from user.
2. Initialize sum = 0.
3. Use a loop from 1 to N.
4. Add each number to sum.
5. Display the final sum.

*/

import java.util.Scanner;

public class math4 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Input from User
        System.out.print("Enter Value of N: ");
        int n = sc.nextInt();

        // Variable to Store Sum
        int sum = 0;

        // Calculate Sum
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }

        // Display Result
        System.out.println("Sum of First " + n + " Natural Numbers = " + sum);

        // Close Scanner
        sc.close();
    }
}