// ---------------- Simple Square Pattern ----------------

/*

Definition:
-----------
A Square Pattern prints the same number of
rows and columns.

Example:
--------

* * * * *
* * * * *
* * * * *
* * * * *
* * * * *

Here:
Rows    = 5
Columns = 5

Logic:
------
1. Outer loop controls rows.
2. Inner loop controls columns.
3. Print "*" in each column.
4. Move to the next line after each row.

*/

public class pat1 {

    public static void main(String[] args) {

        // Number of rows and columns
        int n = 5;

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Inner loop for columns
            for (int j = 1; j <= n; j++) {

                // Print star
                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        * * * * *
        * * * * *
        * * * * *
        * * * * *
        * * * * *
        */
    }
}