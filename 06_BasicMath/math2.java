// ---------------- Add Two Numbers in Java ----------------

/*

Definition:
-----------
Addition is a mathematical operation used to
find the total of two or more numbers.

Formula:
--------
sum = firstNumber + secondNumber

Example:
--------
if:
firstNumber = 10
secondNumber = 20

Then:
sum = 10 + 20
sum = 30

*/

import java.util.Scanner;

public class math2 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take First Number Input
        System.out.print("Enter First Number: ");
        int num1 = sc.nextInt();

        // Take Second Number Input
        System.out.print("Enter Second Number: ");
        int num2 = sc.nextInt();

        // Add Both Numbers
        int sum = num1 + num2;

        // Display Result
        System.out.println("Sum = " + sum);

        // Close Scanner
        sc.close();
    }
}