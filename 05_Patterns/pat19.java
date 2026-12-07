// ---------------- Full Diamond Pattern ----------------

/*

Definition:
-----------
A Full Diamond Pattern is formed by combining:

1. Pyramid Pattern
2. Inverted Pyramid Pattern

The number of stars first increases and then
decreases, creating a diamond shape.

Example:
--------

        *
      * * *
    * * * * *
  * * * * * * *
* * * * * * * * *
  * * * * * * *
    * * * * *
      * * *
        *

Here:

Upper Part:
Row 1 -> 1 Star
Row 2 -> 3 Stars
Row 3 -> 5 Stars
Row 4 -> 7 Stars
Row 5 -> 9 Stars

Lower Part:
Row 1 -> 7 Stars
Row 2 -> 5 Stars
Row 3 -> 3 Stars
Row 4 -> 1 Star

Logic:
------
1. Divide the pattern into Upper and Lower parts.
2. Upper part prints a Pyramid.
3. Number of spaces decreases in each row.
4. Number of stars increases by 2 in each row.
5. Lower part prints an Inverted Pyramid.
6. Number of spaces increases in each row.
7. Number of stars decreases by 2 in each row.
8. Move to the next line after each row.

*/

public class pat19 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;
        
        //---------------- Upper Part (Pyramid)-------------------
    
        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            // Print stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }

        
        // -------------- Lower Part (Inverted Pyramid) ----------------

        // Outer loop for rows
        for (int i = n - 1; i >= 1; i--) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            // Print stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

                *
              * * *
            * * * * *
          * * * * * * *
        * * * * * * * * *
          * * * * * * *
            * * * * *
              * * *
                *
        */
    }
}