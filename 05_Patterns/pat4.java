// ---------------- Right Triangle (Right Aligned) ----------------

/*

Definition:
-----------
A Right Aligned Triangle Pattern prints stars
in increasing order, aligned towards the right side.

Example:
--------

        *
      * *
    * * *
  * * * *
* * * * *

Here:
Row 1 -> 4 Spaces, 1 Star
Row 2 -> 3 Spaces, 2 Stars
Row 3 -> 2 Spaces, 3 Stars
Row 4 -> 1 Space , 4 Stars
Row 5 -> 0 Space , 5 Stars

Logic:
------
1. Outer loop controls rows.
2. First inner loop prints spaces.
3. Number of spaces decreases in each row.
4. Second inner loop prints stars.
5. Number of stars equals the row number.
6. Move to the next line after each row.

*/

public class pat4 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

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