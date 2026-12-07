// ---------------- Inverted Right Triangle ----------------

/*

Definition:
-----------
An Inverted Right Triangle Pattern prints stars
in decreasing order row by row.

Example:
--------

* * * * *
* * * *
* * *
* *
*

Here:
Row 1 -> 5 Stars
Row 2 -> 4 Stars
Row 3 -> 3 Stars
Row 4 -> 2 Stars
Row 5 -> 1 Star

Logic:
------
1. Outer loop controls rows.
2. Inner loop prints stars.
3. Number of stars decreases in each row.
4. Start with n stars and reduce one star
   after every row.
5. Move to the next line after each row.

*/

public class pat3 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = n; i >= 1; i--) {

            // Print stars equal to current row value
            for (int j = 1; j <= i; j++) {

                // Print star
                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        * * * * *
        * * * *
        * * *
        * *
        *
        */
    }
}