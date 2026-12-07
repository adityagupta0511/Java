// ---------------- Butterfly Number Pattern ----------------

/*

Definition:
-----------
A Butterfly Number Pattern is formed by
combining two mirrored number triangles.

The pattern has:

1. Left Increasing Numbers
2. Middle Spaces
3. Right Decreasing Numbers

The upper half expands and the lower half contracts, 
creating a butterfly shape.

Example:
--------

1                1
1 2            2 1
1 2 3        3 2 1
1 2 3 4    4 3 2 1
1 2 3 4 5 5 4 3 2 1
1 2 3 4    4 3 2 1
1 2 3        3 2 1
1 2            2 1
1                1

Logic:
------
1. Divide the pattern into Upper and Lower parts.
2. Print increasing numbers on the left side.
3. Print spaces in the middle.
4. Print decreasing numbers on the right side.
5. In the upper part:
   - Numbers increase.
   - Spaces decrease.
6. In the lower part:
   - Numbers decrease.
   - Spaces increase.
7. Move to the next line after each row.

*/

public class pat14 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        //----------------- Upper Part--------------------------

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print increasing numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            // Print middle spaces
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print("  ");
            }

            // Print decreasing numbers
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }

            // Move to next line
            System.out.println();
        }

        //------------------ Lower Part ------------------------
        
        // Outer loop for rows
        for (int i = n - 1; i >= 1; i--) {

            // Print increasing numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            // Print middle spaces
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print("  ");
            }

            // Print decreasing numbers
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        1                1
        1 2            2 1
        1 2 3        3 2 1
        1 2 3 4    4 3 2 1
        1 2 3 4 5 5 4 3 2 1
        1 2 3 4    4 3 2 1
        1 2 3        3 2 1
        1 2            2 1
        1                1
        */
    }
}