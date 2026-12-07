// ---------------- Swapping Two Numbers in Java ----------------

/*

Definition:
-----------
Swapping means exchanging the values
of two variables.

Example:
--------
Before Swapping:
a = 10
b = 20

After Swapping:
a = 20
b = 10

Why Swapping?
-------------
Swapping is used in:
1. Sorting Algorithms
2. Searching Algorithms
3. Data Manipulation
4. Interview Questions

Logic:
------
Step 1: Store first number in a temporary variable.
Step 2: Assign second number to first number.
Step 3: Assign temporary value to second number.

*/

import java.util.Scanner;

public class math26 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take First Number Input
        System.out.print("Enter First Number : ");
        int num1 = sc.nextInt();

        // Take Second Number Input
        System.out.print("Enter Second Number: ");
        int num2 = sc.nextInt();

        System.out.println();

        // Display Values Before Swapping
        System.out.println("Before Swapping");
        System.out.println("Number: " + num1 + ", " + num2);
    
        // Swapping Logic
        int temp = num1;
        num1 = num2;
        num2 = temp;

        System.out.println();

        // Display Values After Swapping
        System.out.println("After Swapping");
        System.out.println("Number: " + num1 + ", " + num2);

        // Close Scanner
        sc.close();
    }
}