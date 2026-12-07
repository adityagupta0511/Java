// ---------------- Multiplication Table Program in Java ----------------

/*

Definition:
-----------
This program prints the multiplication table
of a given number.

Multiplication Table:
---------------------
A multiplication table shows the result of
multiplying a number by 1, 2, 3, ... and so on.

Example:
--------
Input:
5

Output:
5 × 1 = 5
5 × 2 = 10
5 × 3 = 15
...
5 × 10 = 50

Formula:
--------
Result = Number × Multiplier

Logic:
------
1. Take a number as input.
2. Run a loop from 1 to 10.
3. Multiply the number by the loop variable.
4. Display the result.
5. Continue until 10.

*/

import java.util.Scanner;

public class math19 {
    public static void main(String[] args) {

        // Create Scanner Objec
        Scanner sc = new Scanner(System.in);

        // Take Number Input
        System.out.print("Enter a Number: ");
        int num = sc.nextInt();

        // Display Heading
        System.out.println("----------- TABLE OF " + num + " -----------");

        // Generate Multiplication Table
        for (int i = 1; i <= 10; i++) {
            int result = num * i;
            System.out.println(num + " x " + i + " = " + result);
        }

        // Close Scanner
        sc.close();
    }
}