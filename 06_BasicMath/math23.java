// ---------------- Area and Circumference of Circle in Java ----------------

/*

Definition:
-----------
A Circle is a round shape in which every point on the boundary 
is at the same distance from the center.

Radius (r):
-----------
The distance from the center of the circle to its boundary.

Circle Formulas:
----------------
Area = π × r × r
Circumference = 2 × π × r

Where: π (Pi) = 3.14159...
In Java: Math.PI

Example:
--------
Radius = 7
Area = π × 7 × 7 = 153.94
Circumference = 2 × π × 7 = 43.98

Logic:
------
1. Take radius as input.
2. Calculate area using:
      π × r × r
3. Calculate circumference using:
      2 × π × r
4. Display the results.

*/

import java.util.Scanner;

public class math23 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Radius Input
        System.out.print("Enter Radius of Circle: ");
        double radius = sc.nextDouble();

        // Calculate Area
        double area = Math.PI * radius * radius;

        // Calculate Circumference
        double circumference = 2 * Math.PI * radius;

        // Display Results
        System.out.println("----------- RESULT -----------");
        System.out.printf("Area of Circle = %.2f%n",area);
        System.out.printf("Circumference of Circle = %.2f%n",circumference);

        // Close Scanner
        sc.close();
    }
}