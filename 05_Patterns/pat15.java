// ---------------- Number Pyramid (Centered) ----------------

/*

Definition:
-----------
A Number Pyramid Pattern prints numbers in a
centered pyramid shape.

The numbers first increase and then decrease
in every row.

Example:
--------

        1
      1 2 1
    1 2 3 2 1
  1 2 3 4 3 2 1
1 2 3 4 5 4 3 2 1

Here:
Row 1 -> 1
Row 2 -> 1 2 1
Row 3 -> 1 2 3 2 1
Row 4 -> 1 2 3 4 3 2 1
Row 5 -> 1 2 3 4 5 4 3 2 1

Logic:
------
1. Outer loop controls rows.
2. First inner loop prints leading spaces.
3. Second inner loop prints increasing numbers.
4. Third inner loop prints decreasing numbers.
5. Combine both number sequences to form a pyramid.
6. Move to the next line after each row.

*/

public class pat15 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            // Print increasing numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            // Print decreasing numbers
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

                1
              1 2 1
            1 2 3 2 1
          1 2 3 4 3 2 1
        1 2 3 4 5 4 3 2 1
        */
    }
}