// ---------------- Pyramid (Triangle Centered) ----------------

/*

Definition:
-----------
A Pyramid Pattern prints stars in the shape
of a centered triangle.

Example:
--------

        *
      * * *
    * * * * *
  * * * * * * *
* * * * * * * * *

Here:
Row 1 -> 4 Spaces, 1 Star
Row 2 -> 3 Spaces, 3 Stars
Row 3 -> 2 Spaces, 5 Stars
Row 4 -> 1 Space , 7 Stars
Row 5 -> 0 Space , 9 Stars

Logic:
------
1. Outer loop controls rows.
2. First inner loop prints leading spaces.
3. Number of spaces decreases in each row.
4. Second inner loop prints stars.
5. Number of stars increases by 2 in each row.
6. Move to the next line after each row.

*/

public class pat5 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            // Print stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

                *
              * * *
            * * * * *
          * * * * * * *
        * * * * * * * * *
        */
    }
}