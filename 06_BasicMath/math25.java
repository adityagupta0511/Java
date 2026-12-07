// ---------------- Area of Triangle in Java ----------------

/*

Definition:
-----------
A Triangle is a polygon having three sides
and three angles.

Methods to Find Area:
---------------------
1. Using Base and Height
2. Using Heron's Formula

--------------------------------------------------
METHOD 1 : Using Base and Height
--------------------------------------------------
Formula:
Area = (Base × Height) / 2

Example:
Base   = 10
Height = 5

Area = (10 × 5) / 2
Area = 25

--------------------------------------------------
METHOD 2 : Using Heron's Formula
--------------------------------------------------
Used when all three sides are known.

Step 1:
s = (a + b + c) / 2
where s = Semi-Perimeter

Step 2:
Area = √[s(s-a)(s-b)(s-c)]

Example:
a = 3
b = 4
c = 5

s = (3 + 4 + 5)/2
s = 6

Area = √[6 × 3 × 2 × 1]
Area = √36
Area = 6

*/

import java.util.Scanner;

public class math25 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // ==================================================
        // METHOD 1 : USING BASE AND HEIGHT
        // ==================================================
        System.out.println("----- METHOD 1 : BASE AND HEIGHT -----");

        // Take Base Input
        System.out.print("Enter Base of Triangle   : ");
        double base = sc.nextDouble();

        // Take Height Input
        System.out.print("Enter Height of Triangle : ");
        double height = sc.nextDouble();

        // Calculate Area
        double areaUsingBaseHeight = (base * height) / 2;
        System.out.printf("Area of Triangle = %.2f%n",areaUsingBaseHeight);

        // ==================================================
        // METHOD 2 : USING HERON'S FORMULA
        // ==================================================
        System.out.println("----- METHOD 2 : HERON'S FORMULA -----");

        // Take Side Inputs
        System.out.print("Enter Side A : ");
        double sideA = sc.nextDouble();

        System.out.print("Enter Side B : ");
        double sideB = sc.nextDouble();

        System.out.print("Enter Side C : ");
        double sideC = sc.nextDouble();

        // Calculate Semi-Perimeter
        double semiPerimeter = (sideA + sideB + sideC) / 2.0;

        // Calculate Area Using Heron's Formula
        double areaUsingHeron = Math.sqrt(
                semiPerimeter
                * (semiPerimeter - sideA)
                * (semiPerimeter - sideB)
                * (semiPerimeter - sideC)
        );

        // Display Result
        System.out.printf("Area Using Heron's Formula = %.2f%n", areaUsingHeron);

        // Close Scanner
        sc.close();
    }
}