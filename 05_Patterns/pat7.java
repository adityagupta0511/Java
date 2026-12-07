// ---------------- Hollow Rectangle Pattern ----------------

/*

Definition:
-----------
A Hollow Rectangle Pattern prints stars only
on the border and leaves the inside empty.

Example:
--------

* * * * * *
*         *
*         *
*         *
* * * * * *

Here:
Rows    = 5
Columns = 6

Logic:
------
1. Outer loop controls rows.
2. Inner loop controls columns.
3. Print stars on the border positions.
4. Print spaces inside the rectangle.
5. Move to the next line after each row.

Border Conditions:
------------------

Top Row    -> i == 1
Bottom Row -> i == rows
First Col  -> j == 1
Last Col   -> j == cols

If any of these conditions are true, print a star (*).
Otherwise, print a space.

*/

public class pat7 {

    public static void main(String[] args) {

        // Number of rows
        int rows = 5;

        // Number of columns
        int cols = 6;

        // Outer loop for rows
        for (int i = 1; i <= rows; i++) {

            // Inner loop for columns
            for (int j = 1; j <= cols; j++) {

                // Check border positions
                if (i == 1 || i == rows || j == 1 || j == cols) {

                    // Print border star
                    System.out.print("* ");
                }
                else {

                    // Print inner space
                    System.out.print("  ");
                }
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        * * * * * *
        *         *
        *         *
        *         *
        * * * * * *
        */
    }
}