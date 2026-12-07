// ---------------- Hourglass Half Pattern ----------------

/*

Definition:
-----------
An Hourglass Half Pattern is formed by combining:

1. An Inverted Right Triangle
2. A Right Triangle

The number of stars first decreases and then increases.

Example:
--------

* * * * *
* * * *
* * *
* *
*
*
* *
* * *
* * * *
* * * * *

Here:
Upper Half:
5, 4, 3, 2, 1 Stars

Lower Half:
1, 2, 3, 4, 5 Stars

Logic:
------
1. Divide the pattern into two parts.
2. First print an inverted triangle.
3. Number of stars decreases in each row.
4. Then print a normal triangle.
5. Number of stars increases in each row.
6. Move to the next line after each row.

*/

public class pat8 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Upper Half (Decreasing)

        
        // Outer loop for rows
        for (int i = n; i >= 1; i--) {

            // Print stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            // Move to next line
            System.out.println();
        }
       
        // Lower Half (Increasing)
        
        
        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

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
        *
        * *
        * * *
        * * * *
        * * * * *
        */
    }
}