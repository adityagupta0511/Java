// ---------------- Print First N Natural Numbers in Java ----------------

/*

Definition:
-----------
Natural Numbers are positive counting numbers
starting from 1.

Examples:
----------
1, 2, 3, 4, 5, 6, 7, ...

Formula:
--------
First N Natural Numbers
1 to N

Logic:
------
Start from 1 and keep printing numbers until N is reached.

*/

import java.util.Scanner;

public class math3 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Input from User
        System.out.print("Enter Value of N: ");
        int n = sc.nextInt();

        // Display Heading
        System.out.println("First " + n + " Natural Numbers:");

        // Print Natural Numbers
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }

        // Close Scanner
        sc.close();
    }
}