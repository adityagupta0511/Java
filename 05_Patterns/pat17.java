// ---------------- Character Triangle (Same Letter) ----------------

/*

Definition:
-----------
A Character Triangle Pattern prints the same alphabet repeatedly in each row.

The character changes for every row.

Example:
--------

A
B B
C C C
D D D D
E E E E E

Here:
Row 1 -> Print A, 1 Time

Row 2 -> Print B, 2 Times

Row 3 -> Print C, 3 Times

Row 4 -> Print D, 4 Times

Row 5 -> Print E, 5 Times

Logic:
------
1. Outer loop controls rows.
2. Find the character for the current row.
3. Inner loop prints the same character.
4. Number of characters equals the row number.
5. Move to the next line after each row.

*/

public class pat17 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = 0; i < n; i++) {

            // Find character for current row
            char ch = (char) ('A' + i);

            // Print same character multiple times
            for (int j = 0; j <= i; j++) {

                System.out.print(ch + " ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        A
        B B
        C C C
        D D D D
        E E E E E
        */
    }
}