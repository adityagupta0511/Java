// ---------------- Inverted Character Triangle ----------------

/*

Definition:
-----------
An Inverted Character Triangle prints characters in decreasing rows.

The first row contains the maximum characters, and each 
subsequent row contains one less character.

Example:
--------

A B C D E
A B C D
A B C
A B
A

Here:
Row 1 -> A B C D E

Row 2 -> A B C D

Row 3 -> A B C

Row 4 -> A B

Row 5 -> A

Logic:
------
1. Outer loop controls rows.
2. Start the outer loop from n and decrease it.
3. Inner loop prints characters from A onwards.
4. Number of characters decreases by 1 in each row.
5. Move to the next line after each row.

*/

public class pat18 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = n; i >= 1; i--) {

            // Print characters from A onwards
            for (char ch = 'A'; ch < 'A' + i; ch++) {

                System.out.print(ch + " ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        A B C D E
        A B C D
        A B C
        A B
        A
        */
    }
}