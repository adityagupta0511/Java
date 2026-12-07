// ---------------- Day Name Finder in Java ----------------

/*

Definition:
-----------
This program finds the day name based on the 
day number entered by the user.

Day Numbers:
------------
1 -> Monday
2 -> Tuesday
3 -> Wednesday
4 -> Thursday
5 -> Friday
6 -> Saturday
7 -> Sunday

Example:
--------
Input:
3

Output:
Wednesday

Logic:
------
1. Take day number as input.
2. Use switch statement.
3. Match the day number with a case.
4. Display the corresponding day name.
5. If number is not between 1 and 7,
   display an error message.

*/

import java.util.Scanner;

public class math32 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Day Number Input
        System.out.print("Enter Day Number (1-7): ");
        int day = sc.nextInt();

        // Find Day Name
        switch (day) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid Day Number");
        }

        // Close Scanner
        sc.close();
    }
}