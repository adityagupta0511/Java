// ---------------- Calculator Program in Java ----------------

/*

Definition:
-----------
A Calculator is a program that performs
mathematical operations on numbers.

Operations Supported:
---------------------
+  → Addition
-  → Subtraction
*  → Multiplication
/  → Division
%  → Modulus (Remainder)

Example:
--------

Input:
First Number  = 10
Second Number = 5
Operator      = +

Output:
10 + 5 = 15

Logic:
------
1. Take two numbers as input.
2. Take an operator as input.
3. Use switch statement to identify the operation.
4. Perform the selected operation.
5. Display the result.

*/

import java.util.Scanner;

public class math21 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take First Number Input
        System.out.print("Enter First Number: ");
        double num1 = sc.nextDouble();

        // Take Second Number Input
        System.out.print("Enter Second Number: ");
        double num2 = sc.nextDouble();

        // Take Operator Input
        System.out.print("Enter Operator (+, -, *, /, %): ");
        char operator = sc.next().charAt(0);

        // Variable to Store Result
        double result = 1;

        // Perform Operation
        switch (operator) {

            // Addition
            case '+':
                result = num1 + num2;
                break;

            // Substraction
            case '-':
                result = num1 - num2;
                break;

            // Multiply
            case '*':
                result = num1 * num2;
                break;

            // Division
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Division by Zero is Not Allowed.");
                }

                result = num1 / num2;
                break;

            // Modulus
            case '%': 
                result = num1 % num2; 
                break; 

            // Invalid operator 
            default:
                System.out.println("Invalid operator!"); 
        }

        // Display Result
        System.out.println(num1 + " " +operator + " " +num2 + " = " +result);

        // Close Scanner
        sc.close();
    }
}