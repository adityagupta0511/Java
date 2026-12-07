// ---------------- Greatest Number Among Three Numbers in Java ----------------

/*

Definition:
-----------
This program finds the greatest (largest) number among three given numbers.

Example:
--------

Input:
First Number  = 10
Second Number = 45
Third Number  = 25

Output:
45 is Greatest

Logic:
------
1. Take three numbers as input.
2. Compare the first number with the other two.
3. If first number is greater than or equal to both,
   it is the greatest.
4. Otherwise compare the second number.
5. If second number is greater than or equal to both,
   it is the greatest.
6. Otherwise the third number is the greatest.

*/

import java.util.Scanner;

public class math14 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take First Number Input
        System.out.print("Enter First Number: ");
        int a = sc.nextInt();

        // Take Second Number Input
        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        // Take Third Number Input
        System.out.print("Enter Third Number: ");
        int c = sc.nextInt();

        // Find Greatest Number
        if (a >= b && a >= c) {
            System.out.println(a + " is Greatest");

        } else if (b >= a && b >= c) {
            System.out.println(b + " is Greatest");

        } else {
            System.out.println(c + " is Greatest");
        }

        // Close Scanner
        sc.close();
    }
}