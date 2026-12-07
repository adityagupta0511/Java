// ---------------- Swapping Two Numbers Without Third Variable ----------------

/*

Definition:
-----------
Swapping means exchanging the values
of two variables.

In this program, swapping is performed
without using any temporary (third) variable.

Example:
--------
Before Swapping:
a = 10
b = 20

After Swapping:
a = 20
b = 10

Logic:
------
Step 1: a = a + b
Step 2: b = a - b
Step 3: a = a - b

After these operations,
the values of a and b get exchanged.

*/

import java.util.Scanner;

public class math27 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take First Number Input
        System.out.print("Enter First Number : ");
        int a = sc.nextInt();

        // Take Second Number Input
        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        // Display Values Before Swapping
        System.out.println("Before Swapping");
        System.out.println("Number: " + a + ", " + b);

        // Swapping Without Third Variable
        a = a + b;
        b = a - b;
        a = a - b;

        // Display Values After Swapping
        System.out.println("After Swapping");
        System.out.println("Number: " + a + ", " + b);

        // Close Scanner
        sc.close();
    }
}