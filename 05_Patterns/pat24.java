// ---------------- Character Diamond Pattern ----------------

/*

Definition:
-----------
A Character Diamond Pattern is formed by combining:

1. Character Pyramid
2. Inverted Character Pyramid

The characters first increase and then decrease
symmetrically in each row, forming a diamond shape.

Example:
--------

        A
      A B A
    A B C B A
  A B C D C B A
A B C D E D C B A
  A B C D C B A
    A B C B A
      A B A
        A

Here:

Upper Part:
Row 1 -> A

Row 2 -> A B A

Row 3 -> A B C B A

Row 4 -> A B C D C B A

Row 5 -> A B C D E D C B A

Lower Part:
Row 4 -> A B C D C B A

Row 3 -> A B C B A

Row 2 -> A B A

Row 1 -> A

Logic:
------
1. Divide the pattern into Upper and Lower parts.
2. First print leading spaces.
3. Print increasing characters from A to the current row character.
4. Print decreasing characters from the previous character back to A.
5. Upper part expands row by row.
6. Lower part contracts row by row.
7. Move to the next line after each row.

*/

public class pat24 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        //-------------- Upper Part (Character Pyramid) ------------------

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            // Print increasing characters
            for (char ch = 'A'; ch < 'A' + i; ch++) {
                System.out.print(ch + " ");
            }

            // Print decreasing characters
            for (char ch = (char) ('A' + i - 2); ch >= 'A'; ch--) {
                System.out.print(ch + " ");
            }

            // Move to next line
            System.out.println();
        }

        //-------------- Lower Part (Inverted Character Pyramid)-----------

        // Outer loop for rows
        for (int i = n - 1; i >= 1; i--) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            // Print increasing characters
            for (char ch = 'A'; ch < 'A' + i; ch++) {
                System.out.print(ch + " ");
            }

            // Print decreasing characters
            for (char ch = (char) ('A' + i - 2); ch >= 'A'; ch--) {
                System.out.print(ch + " ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

                A
              A B A
            A B C B A
          A B C D C B A
        A B C D E D C B A
          A B C D C B A
            A B C B A
              A B A
                A
        */
    }
}