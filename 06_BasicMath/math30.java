// ---------------- Check Leap Year in Java ----------------

/*

Definition:
-----------
A Leap Year is a year that contains 366 days instead of 365 days.

Extra Day:
----------
February has 29 days instead of 28 days.

Leap Year Rules:
----------------
Rule 1:
--------
If a year is divisible by 400 -> Leap Year

Examples:
1600, 2000, 2400

Rule 2:
--------
If a year is divisible by 4 but not divisible by 100 -> Leap Year

Examples:
2020, 2024, 2028

Rule 3:
--------
Otherwise -> Not a Leap Year

Examples:
1900, 2100, 2025

Examples:
----------
2000 → Leap Year
2024 → Leap Year
1900 → Not Leap Year
2025 → Not Leap Year

Logic:
------
1. Take year as input.
2. Check:
   year % 400 == 0
   OR
   year % 4 == 0
   AND
   year % 100 != 0

3. If condition is true
      Leap Year
4. Otherwise
      Not Leap Year

*/

import java.util.Scanner;

public class math30 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Year Input
        System.out.print("Enter a Year: ");
        int year = sc.nextInt();

        // Check Leap Year
        if ((year % 400 == 0) ||
            (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " is a Leap Year");

        } else {
            System.out.println(year + " is Not a Leap Year");
        }

        // Close Scanner
        sc.close();
    }
}