// ---------------- Greatest Number Between Two Numbers in Java ----------------

/*

Definition:
-----------
This program finds the greater number between two given numbers.

Possible Cases:
---------------
1. First Number > Second Number
2. Second Number > First Number
3. Both Numbers are Equal

Example:
--------
Input:
First Number  = 10
Second Number = 25

Output:
25 is Greater

Logic:
------
1. Take two numbers as input.
2. Compare both numbers.
3. If first number is greater,
   print first number.
4. If second number is greater,
   print second number.
5. Otherwise,
   both numbers are equal.

*/

import java.util.Scanner;

public class math12 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take First Number Input
        System.out.print("Enter First Number: ");
        int num1 = sc.nextInt();

        // Take Second Number Input
        System.out.print("Enter Second Number: ");
        int num2 = sc.nextInt();

        // Compare Numbers
        if (num1 > num2) {
            System.out.println(num1 + " is Greater");

        } else if (num2 > num1) {
            System.out.println(num2 + " is Greater");

        } else {
            System.out.println("Both Numbers are Equal");
        }

        // Close Scanner
        sc.close();
    }
}