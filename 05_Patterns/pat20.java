// ---------------- Character Pyramid Pattern ----------------

/*

Definition:
-----------
A Character Pyramid Pattern prints alphabets
in a centered pyramid shape.

The characters first increase and then decrease
symmetrically in every row.

Example:
--------

        A
      A B A
    A B C B A
  A B C D C B A
A B C D E D C B A

Here:

Row 1 -> A

Row 2 -> A B A

Row 3 -> A B C B A

Row 4 -> A B C D C B A

Row 5 -> A B C D E D C B A

Logic:
------
1. Outer loop controls rows.
2. First inner loop prints leading spaces.
3. Second inner loop prints increasing characters.
4. Third inner loop prints decreasing characters.
5. Combine both character sequences to form a pyramid.
6. Move to the next line after each row.

*/

public class pat20 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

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

        /*
        Output:

                A
              A B A
            A B C B A
          A B C D C B A
        A B C D E D C B A
        */
    }
}