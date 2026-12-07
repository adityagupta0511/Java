// ---------------- Total and Average Marks of 5 Subjects in Java ----------------

/*

Definition:
-----------
This program calculates the Total Marks and Average Marks of 5 subjects.

Formula:
--------
Total = Subject1 + Subject2 + Subject3 + Subject4 + Subject5
Average = Total / Number of Subjects

Example:
--------

Input:
Subject 1 = 80
Subject 2 = 75
Subject 3 = 90
Subject 4 = 85
Subject 5 = 70

Calculation:
Total = 80 + 75 + 90 + 85 + 70 = 400
Average = 400 / 5 = 80.0

Output:
Total   = 400
Average = 80.0

Logic:
------
1. Take marks of 5 subjects as input.
2. Add all marks to find Total.
3. Divide Total by 5 to find Average.
4. Display Total and Average.

*/

import java.util.Scanner;

public class math15 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Marks Input
        System.out.print("Enter Marks of Subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Marks of Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter Marks of Subject 3: ");
        int m3 = sc.nextInt();

        System.out.print("Enter Marks of Subject 4: ");
        int m4 = sc.nextInt();

        System.out.print("Enter Marks of Subject 5: ");
        int m5 = sc.nextInt();

        // Calculate Total
        int total = m1 + m2 + m3 + m4 + m5;

        // Calculate Average
        double average = total / 5.0;

        // Display Result
        System.out.println("Total Marks   = " + total);
        System.out.println("Average Marks = " + average);

        // Close Scanner
        sc.close();
    }
}