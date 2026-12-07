// ---------------- Month Name and Number of Days in Java ----------------

/*

Definition:
-----------
This program displays:

1. Month Name
2. Number of Days

based on the month number entered by the user.

Month Numbers:
--------------
1  -> January      -> 31 Days
2  -> February     -> 28/29 Days
3  -> March        -> 31 Days
4  -> April        -> 30 Days
5  -> May          -> 31 Days
6  -> June         -> 30 Days
7  -> July         -> 31 Days
8  -> August       -> 31 Days
9  -> September    -> 30 Days
10 -> October      -> 31 Days
11 -> November     -> 30 Days
12 -> December     -> 31 Days

Example:
--------
Input:
4

Output:
April - 30 Days

Logic:
------
1. Take month number as input.
2. Use switch statement.
3. Match the month number.
4. Display month name and days.
5. If number is not between 1 and 12,
   display an error message.

*/

import java.util.Scanner;

public class math34 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Month Number Input
        System.out.print("Enter Month Number (1-12): ");
        int month = sc.nextInt();

        // Find Month Name and Days
        switch (month) {

            case 1:
                System.out.println("January - 31 Days");
                break;

            case 2:
                System.out.println("February - 28/29 Days");
                break;

            case 3:
                System.out.println("March - 31 Days");
                break;

            case 4:
                System.out.println("April - 30 Days");
                break;

            case 5:
                System.out.println("May - 31 Days");
                break;

            case 6:
                System.out.println("June - 30 Days");
                break;

            case 7:
                System.out.println("July - 31 Days");
                break;

            case 8:
                System.out.println("August - 31 Days");
                break;

            case 9:
                System.out.println("September - 30 Days");
                break;

            case 10:
                System.out.println("October - 31 Days");
                break;

            case 11:
                System.out.println( "November - 30 Days");
                break;

            case 12:
                System.out.println("December - 31 Days");
                break;

            default:
                System.out.println("Invalid Month Number");
        }

        // Close Scanner
        sc.close();
    }
}