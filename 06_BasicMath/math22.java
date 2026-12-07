// ---------------- Area and Perimeter of Rectangle in Java ----------------

/*

Definition:
-----------
A Rectangle is a four-sided shape in which:
1. Opposite sides are equal.
2. All angles are 90°.

Rectangle Formulas:
-------------------
Area = Length × Width
Perimeter = 2 × (Length + Width)

Example:
--------
Length = 10
Width  = 5

Area = 10 × 5 = 50
Perimeter = 2 × (10 + 5) = 30

Logic:
------
1. Take length and width as input.
2. Calculate area using: length × width
3. Calculate perimeter using: 2 × (length + width)
4. Display the results.

*/

import java.util.Scanner;

public class math22 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Length Input
        System.out.print("Enter Length: ");
        double length = sc.nextDouble();

        // Take Width Input
        System.out.print("Enter Width: ");
        double width = sc.nextDouble();

        // Calculate Area
        double area = length * width;

        // Calculate Perimeter
        double perimeter = 2 * (length + width);

        // Display Results
        System.out.println("Area of Rectangle      = " + area);
        System.out.println("Perimeter of Rectangle = " + perimeter);

        // Close Scanner
        sc.close();
    }
}