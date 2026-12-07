// ---------------- Salary Tax Calculator in Java ----------------

/*

Definition:
-----------
This program calculates the tax amount and
remaining salary based on salary slabs.

Tax Rules:
----------
Salary <= 250000
Tax = 0%

Salary <= 500000
Tax = 5%

Salary <= 1000000
Tax = 20%

Salary > 1000000
Tax = 30%

Example:
--------
Input:
Salary = 600000

Tax = 20% of 600000
    = 120000

Salary After Tax
    = 600000 - 120000
    = 480000

Logic:
------
1. Take salary input from user.
2. Check salary slab.
3. Calculate tax according to slab.
4. Calculate remaining salary.
5. Display tax amount and net salary.

*/

import java.util.Scanner;

public class math20 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Salary Input
        System.out.print("Enter Your Salary: ");
        double salary = sc.nextDouble();

        // Variable to Store Tax
        double tax = 0;

        // Calculate Tax
        if (salary <= 250000) {
            tax = 0;

        } else if (salary <= 500000) {
            tax = salary * 0.05;

        } else if (salary <= 1000000) {
            tax = salary * 0.20;

        } else {
            tax = salary * 0.30;
        }

        // Calculate Remaining Salary
        double netSalary = salary - tax;

        // Display Results
        System.out.println("Salary           = " + salary);
        System.out.println("Tax Amount       = " + tax);
        System.out.println("Salary After Tax = " + netSalary);

        // Close Scanner
        sc.close();
    }
}