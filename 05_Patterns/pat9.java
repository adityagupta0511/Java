// ---------------- Number Triangle (Row Number) ----------------

/*

Definition:
-----------
A Number Triangle Pattern prints the current
row number repeatedly in each row.

Example:
--------

1
2 2
3 3 3
4 4 4 4
5 5 5 5 5

Here:
Row 1 -> Print 1, 1 Time
Row 2 -> Print 2, 2 Times
Row 3 -> Print 3, 3 Times
Row 4 -> Print 4, 4 Times
Row 5 -> Print 5, 5 Times

Logic:
------
1. Outer loop controls rows.
2. Inner loop controls the number of values printed.
3. Print the current row number.
4. Number of values equals the row number.
5. Move to the next line after each row.

*/

public class pat9 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print current row number
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        1
        2 2
        3 3 3
        4 4 4 4
        5 5 5 5 5
        */
    }
}