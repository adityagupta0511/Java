// ---------------- Sandglass Pattern ----------------

/*

Definition:
-----------
A Sandglass Pattern is formed by combining:

1. Inverted Right Triangle
2. Right Triangle

with leading spaces.

The number of stars first decreases and then
increases, creating a sandglass shape.

Example:
--------

* * * * *
 * * * *
  * * *
   * *
    *
   * *
  * * *
 * * * *
* * * * *

Here:

Upper Part:
Row 1 -> 5 Stars
Row 2 -> 4 Stars
Row 3 -> 3 Stars
Row 4 -> 2 Stars
Row 5 -> 1 Star

Lower Part:
Row 1 -> 2 Stars
Row 2 -> 3 Stars
Row 3 -> 4 Stars
Row 4 -> 5 Stars

Logic:
------
1. Divide the pattern into Upper and Lower parts.
2. Print leading spaces before stars.
3. In the upper part:
   - Spaces increase.
   - Stars decrease.
4. In the lower part:
   - Spaces decrease.
   - Stars increase.
5. Move to the next line after each row.

*/

public class pat25 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        //---------- Upper Part (Inverted Triangle)-----------------
        
        // Outer loop for rows
        for (int i = n; i >= 1; i--) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Print stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }

        
        //----------- Lower Part (Normal Triangle)-------------------

        // Start from 2 to avoid printing the middle row twice
        for (int i = 2; i <= n; i++) {

            // Print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Print stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        * * * * *
         * * * *
          * * *
           * *
            *
           * *
          * * *
         * * * *
        * * * * *
        */
    }
}