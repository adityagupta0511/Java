// ---------------- Matrix Transpose in 2D Array ----------------

/*

Definition:
-----------
Transpose of a matrix means converting rows
into columns and columns into rows.

In transpose:

Original Matrix:
Rows    → Columns
Columns → Rows

Formula:
--------
transpose[j][i] = matrix[i][j]

Example:
--------
Original Matrix:
1 2 3
4 5 6

Transpose Matrix:
1 4
2 5
3 6

Algorithm:
----------
1. Create a matrix.
2. Create a transpose matrix.
3. Traverse the original matrix.
4. Swap row and column indexes.
5. Store values in transpose matrix.
6. Display transpose matrix.

Important Formula:
------------------
transpose[j][i] = matrix[i][j]

Time Complexity:
----------------
O(rows × columns)

Space Complexity:
-----------------
O(rows × columns)

Applications:
-------------
1. Matrix Mathematics
2. Computer Graphics
3. Data Science
4. Machine Learning
5. Scientific Computing

*/

public class arr2d10 {
    public static void main(String[] args) {

        // Create Matrix
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        // Create Transpose Matrix
        int[][] transpose = new int[matrix[0].length][matrix.length];

        // Display Original Matrix
        System.out.println("Original Matrix:");

        // Traverse Rows
        for (int i = 0; i < matrix.length; i++) {

            // Traverse Columns
            for (int j = 0; j < matrix[i].length; j++) {

                // Display Element
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Matrix Transpose
        
        // Traverse Rows
        for (int i = 0; i < matrix.length; i++) {

            // Traverse Columns
            for (int j = 0; j < matrix[i].length; j++) {

                // Swap Row and Column
                transpose[j][i] = matrix[i][j];
            }
        }

        // Display Transpose Matrix
        System.out.println("\nTranspose Matrix:");

        // Traverse Rows
        for (int i = 0; i < transpose.length; i++) {

            // Traverse Columns
            for (int j = 0; j < transpose[i].length; j++) {

                // Display Element
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }

        /*
        Output:

        Original Matrix:
        1 2 3
        4 5 6

        Transpose Matrix:
        1 4
        2 5
        3 6
        
        */
    }
}