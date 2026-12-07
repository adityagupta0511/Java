// ---------------- Number Triangle (Column Number) ----------------

/*

Definition:
-----------
A Number Triangle Pattern prints the column
numbers in each row.

Example:
--------

1
1 2
1 2 3
1 2 3 4
1 2 3 4 5

Here:
Row 1 -> Print 1
Row 2 -> Print 1 2
Row 3 -> Print 1 2 3
Row 4 -> Print 1 2 3 4
Row 5 -> Print 1 2 3 4 5

Logic:
------
1. Outer loop controls rows.
2. Inner loop controls columns.
3. Print the current column number.
4. Number of values equals the row number.
5. Move to the next line after each row.

*/

public class pat10 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print column numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5
        */
    }
}