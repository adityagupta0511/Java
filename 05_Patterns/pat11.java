// ---------------- Inverted Number Triangle ----------------

/*

Definition:
-----------
An Inverted Number Triangle prints numbers
in decreasing rows.

The first row contains the maximum numbers,
and each subsequent row contains one less number.

Example:
--------

1 2 3 4 5
1 2 3 4
1 2 3
1 2
1

Here:
Row 1 -> Print 1 to 5
Row 2 -> Print 1 to 4
Row 3 -> Print 1 to 3
Row 4 -> Print 1 to 2
Row 5 -> Print 1

Logic:
------
1. Outer loop controls rows.
2. Start the outer loop from n and decrease it.
3. Inner loop prints numbers from 1 to i.
4. Number of values decreases by 1 in each row.
5. Move to the next line after each row.

*/

public class pat11 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = n; i >= 1; i--) {

            // Print numbers from 1 to i
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        1 2 3 4 5
        1 2 3 4
        1 2 3
        1 2
        1
        */
    }
}