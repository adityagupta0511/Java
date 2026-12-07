// ---------------- Number Diamond Pattern ----------------

/*

Definition:
-----------
A Number Diamond Pattern is formed by combining:

1. Number Pyramid
2. Inverted Number Pyramid

The numbers first increase and then decrease
symmetrically in each row, forming a diamond shape.

Example:
--------

        1
      1 2 1
    1 2 3 2 1
  1 2 3 4 3 2 1
1 2 3 4 5 4 3 2 1
  1 2 3 4 3 2 1
    1 2 3 2 1
      1 2 1
        1

Here:

Upper Part:
Row 1 -> 1

Row 2 -> 1 2 1

Row 3 -> 1 2 3 2 1

Row 4 -> 1 2 3 4 3 2 1

Row 5 -> 1 2 3 4 5 4 3 2 1

Lower Part:
Row 4 -> 1 2 3 4 3 2 1

Row 3 -> 1 2 3 2 1

Row 2 -> 1 2 1

Row 1 -> 1

Logic:
------
1. Divide the pattern into Upper and Lower parts.
2. First print leading spaces.
3. Print increasing numbers from 1 to i.
4. Print decreasing numbers from i-1 to 1.
5. Upper part expands row by row.
6. Lower part contracts row by row.
7. Move to the next line after each row.

*/

public class pat23 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;
        
        //------------ Upper Part (Number Pyramid)--------------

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

        
        //------------- Lower Part (Inverted Number Pyramid) ------------
      
        // Outer loop for rows
        for (int i = n - 1; i >= 1; i--) {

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
          1 2 3 4 3 2 1
            1 2 3 2 1
              1 2 1
                1
        */
    }
}