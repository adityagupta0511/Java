// ---------------- Hollow Diamond Pattern ----------------

/*

Definition:
-----------
A Hollow Diamond Pattern is a diamond-shaped pattern where only 
the boundary stars are printed and the inside area remains empty.

It is formed by combining:

1. Hollow Pyramid
2. Hollow Inverted Pyramid

Example:
--------

        *
      *   *
    *       *
  *           *
*               *
  *           *
    *       *
      *   *
        *

Logic:
------
1. Divide the pattern into Upper and Lower parts.
2. First print leading spaces for alignment.
3. Print stars only at boundary positions.
4. Print spaces inside the diamond.
5. Upper part expands.
6. Lower part contracts.
7. Move to the next line after each row.

*/

public class pat22 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;
     
        // ----------- Upper Part (Hollow Pyramid) ----------------
        
        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            // Print hollow portion
            for (int j = 1; j <= (2 * i - 1); j++) {

                // Print star at boundary
                if (j == 1 || j == (2 * i - 1)) {
                    System.out.print("* ");
                }
                else {

                    // Print inner spaces
                    System.out.print("  ");
                }
            }

            // Move to next line
            System.out.println();
        }

        // ------------- Lower Part (Hollow Inverted Pyramid) ---------------
  
        // Outer loop for rows
        for (int i = n - 1; i >= 1; i--) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            // Print hollow portion
            for (int j = 1; j <= (2 * i - 1); j++) {

                // Print star at boundary
                if (j == 1 || j == (2 * i - 1)) {
                    System.out.print("* ");
                }
                else {

                    // Print inner spaces
                    System.out.print("  ");
                }
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

                *
              *   *
            *       *
          *           *
        *               *
          *           *
            *       *
              *   *
                *
        */
    }
}