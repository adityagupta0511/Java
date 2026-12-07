// ---------------- Area and Perimeter of Square in Java ----------------

/*

Definition:
-----------
A Square is a four-sided shape in which:

1. All sides are equal.
2. All angles are 90°.

Square Formulas:
----------------
Area = Side × Side
Perimeter = 4 × Side

Example:
--------
Side = 5
Area = 5 × 5 = 25
Perimeter = 4 × 5 = 20

Logic:
------
1. Take side length as input.
2. Calculate area using: side × side
3. Calculate perimeter using: 4 × side
4. Display the results.

*/

import java.util.Scanner;

public class math24 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Side Input
        System.out.print("Enter Side of Square: ");
        double side = sc.nextDouble();

        // Calculate Area
        double area = side * side;

        // Calculate Perimeter
        double perimeter = 4 * side;

        // Display Results
        System.out.println("----------- RESULT -----------");
        System.out.println("Area of Square      = " + area);
        System.out.println("Perimeter of Square = " + perimeter);

        // Close Scanner
        sc.close();
    }
}