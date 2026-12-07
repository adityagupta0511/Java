// ---------------- Right Triangle (Increasing) ----------------

/*

Definition:
-----------
A Right Triangle Pattern prints stars in an
increasing order row by row.

Example:
--------

*
* *
* * *
* * * *
* * * * *

Here:
Row 1 -> 1 Star
Row 2 -> 2 Stars
Row 3 -> 3 Stars
Row 4 -> 4 Stars
Row 5 -> 5 Stars

Logic:
------
1. Outer loop controls rows.
2. Inner loop prints stars.
3. Number of stars equals the row number.
4. Move to the next line after each row.

*/

public class pat2 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print stars equal to row number
            for (int j = 1; j <= i; j++) {

                // Print star
                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        *
        * *
        * * *
        * * * *
        * * * * *
        */
    }
}