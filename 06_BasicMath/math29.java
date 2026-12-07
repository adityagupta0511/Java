// ---------------- Positive or Negative Number in Java ----------------

/*

Definition:
-----------
This program checks whether a number is:

1. Positive Number
2. Negative Number
3. Zero

Number Types:
-------------

Positive Number:
----------------
A number greater than 0.

Examples:
1, 25, 40

Negative Number:
----------------
A number less than 0.

Examples:
-1, -3, -9

Zero:
-----
A number equal to 0.

Example: 0

Logic:
------
1. Take a number as input.
2. If number > 0
      Positive Number
3. Else if number < 0
      Negative Number
4. Otherwise
      Number is Zero

*/

import java.util.Scanner;

public class math29 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Number Input
        System.out.print("Enter a Number: ");
        int num = sc.nextInt();

        // Check Number Type
        if (num > 0) {
            System.out.println(num + " is a Positive Number");

        } else if (num < 0) {
            System.out.println(num + " is a Negative Number");

        } else {
            System.out.println("Number is Zero");
        }

        // Close Scanner
        sc.close();
    }
}