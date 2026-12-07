// ---------------- Character Box (Border) ----------------

/*

Definition:
-----------
A Character Box Pattern prints a character
only on the border of a square.

The inner area remains empty, creating a
hollow box effect.

Example:
--------

A A A A A
A       A
A       A
A       A
A A A A A

Here:
Rows    = 5
Columns = 5

Logic:
------
1. Outer loop controls rows.
2. Inner loop controls columns.
3. Print 'A' on border positions.
4. Print spaces inside the box.
5. Move to the next line after each row.

Border Conditions:
------------------

Top Row    -> i == 1
Bottom Row -> i == n
First Col  -> j == 1
Last Col   -> j == n

If any condition is true, print 'A'.
Otherwise, print spaces.

*/

public class pat21 {

    public static void main(String[] args) {

        // Size of box
        int n = 5;

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Inner loop for columns
            for (int j = 1; j <= n; j++) {

                // Check border position
                if (i == 1 || i == n || j == 1 || j == n) {

                    // Print border character
                    System.out.print("A ");
                }
                else {

                    // Print inner space
                    System.out.print("  ");
                }
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        A A A A A
        A       A
        A       A
        A       A
        A A A A A
        */
    }
}