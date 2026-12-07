// ---------------- Find Divisible by 5 or Not in Java ----------------

/*

Definition:
-----------
This program checks whether a number is divisible by 5 or not.

Divisibility Rule of 5:
-----------------------
A number is divisible by 5 if its remainder becomes 0 when divided by 5.

Formula:
--------
number % 5 == 0

Examples:
----------
10 → Divisible by 5
25 → Divisible by 5
100 → Divisible by 5
17 → Not Divisible by 5
23 → Not Divisible by 5

Logic:
------
1. Take a number as input.
2. Divide the number by 5 using % operator.
3. If remainder is 0:
      Divisible by 5
4. Otherwise:
      Not Divisible by 5

*/

import java.util.Scanner;

public class math31 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Number Input
        System.out.print("Enter a Number: ");
        int num = sc.nextInt();

        // Check Divisibility
        if (num % 5 == 0) {
            System.out.println(num + " is Divisible by 5");

        } else {
            System.out.println(num + " is NOT Divisible by 5");
        }

        // Close Scanner
        sc.close();
    }
}