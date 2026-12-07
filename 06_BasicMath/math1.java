// ---------------- Odd and Even Number in Java ----------------

/*

Definition:
-----------
A number is classified as:

Even Number:
------------
A number that is completely divisible by 2.

Examples:
----------
2, 4, 6, 8, 10, 12, ...

Odd Number:
-----------
A number that is not completely divisible by 2.

Examples:
----------
1, 3, 5, 7, 9, 11, ...

Logic:
------
If remainder is 0 after division by 2, the number is Even.
If remainder is not 0, the number is Odd.

Formula:
---------
number % 2 == 0   -> Even Number
number % 2 != 0   -> Odd Number

*/

import java.util.Scanner;

public class math1 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Input from User
        System.out.print("Enter a Number: ");
        int num = sc.nextInt();

        // Check Odd or Even
        if (num % 2 == 0) {
            System.out.println(num + " is an Even Number");

        } else {
            System.out.println(num + " is an Odd Number");
        }

        // Close Scanner
        sc.close();
    }
}