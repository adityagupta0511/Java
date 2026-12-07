// ---------------- Factors of a Number in Java ----------------

/*

Definition:
-----------
A Factor is a number that divides another
number completely without leaving any remainder.

Formula:
--------
If:
number % factor == 0
Then: 
factor is a factor of the number.

Examples:
----------
Factors of 12:
1 2 3 4 6 12

Because:
12 ÷ 1 = 12
12 ÷ 2 = 6
12 ÷ 3 = 4
12 ÷ 4 = 3
12 ÷ 6 = 2
12 ÷ 12 = 1

All divisions leave remainder 0.

Logic:
------
1. Take a number as input.
2. Start a loop from 1 to number.
3. Check:
      number % i == 0
4. If true, print i.
5. Continue until the loop ends.

*/

import java.util.Scanner;

public class math33 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Number Input
        System.out.print("Enter a Number: ");
        int num = sc.nextInt();

        System.out.println("Factors of " + num + " are:");

        // Find Factors
        for (int i = 1; i <= num; i++) {

            // Check Divisibility
            if (num % i == 0) {
                System.out.print(i + " ");
            }
        }

        // Close Scanner
        sc.close();
    }
}