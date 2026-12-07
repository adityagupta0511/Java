// ---------------- Character Triangle Pattern ----------------

/*

Definition:
-----------
A Character Triangle Pattern prints alphabets in a triangular form.

The characters start from 'A' in every row and increase sequentially.

Example:
--------

A
A B
A B C
A B C D
A B C D E

Here:
Row 1 -> A
Row 2 -> A B
Row 3 -> A B C
Row 4 -> A B C D
Row 5 -> A B C D E

Logic:
------
1. Outer loop controls rows.
2. Inner loop prints characters.
3. Start printing from 'A' in every row.
4. Print characters up to the current row number.
5. Move to the next line after each row.

*/

public class pat16 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print characters from A onwards
            for (char ch = 'A'; ch < 'A' + i; ch++) {
                System.out.print(ch + " ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        A
        A B
        A B C
        A B C D
        A B C D E
        */
    }
}