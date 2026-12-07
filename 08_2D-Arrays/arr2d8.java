// ---------------- Matrix Subtraction in 2D Array ----------------

/*

Definition:
-----------
Matrix Subtraction means subtracting the
corresponding elements of one matrix
from another matrix.

Condition:
----------
Both matrices must have the same number
of rows and columns.

Formula:
--------
result[i][j] = matrixA[i][j] - matrixB[i][j]

Example:
--------

Matrix A:
10 20 30
40 50 60

Matrix B:
1 2 3
4 5 6

Result Matrix:
9 18 27
36 45 54

Algorithm:
----------
1. Create two matrices.
2. Create a result matrix.
3. Traverse both matrices using nested loops.
4. Subtract corresponding elements.
5. Store result in the result matrix.
6. Display the result matrix.

Time Complexity:
----------------
O(rows × columns)

Space Complexity:
-----------------
O(rows × columns)

Applications:
-------------
1. Image Processing
2. Computer Graphics
3. Scientific Calculations
4. Data Analysis
5. Matrix Mathematics

*/

public class arr2d8 {
    public static void main(String[] args) {

        // Create First Matrix
        int[][] matrixA = {
                {10, 20, 30},
                {40, 50, 60}
        };

        // Create Second Matrix
        int[][] matrixB = {
                {1, 2, 3},
                {4, 5, 6}
        };

        // Create Result Matrix
        int[][] result = new int[matrixA.length][matrixA[0].length];

        // Display First Matrix
        System.out.println("Matrix A:");

        // Traverse Rows
        for (int i = 0; i < matrixA.length; i++) {

            // Traverse Columns
            for (int j = 0; j < matrixA[i].length; j++) {

                // Display Element
                System.out.print(matrixA[i][j] + " ");
            }
            System.out.println();
        }

        
        // Display Second Matrix
        System.out.println("\nMatrix B:");

        // Traverse Rows
        for (int i = 0; i < matrixB.length; i++) {

            // Traverse Columns
            for (int j = 0; j < matrixB[i].length; j++) {

                // Display Element
                System.out.print(matrixB[i][j] + " ");
            }
            System.out.println();
        }

        
        // Matrix Subtraction

        // Traverse Rows
        for (int i = 0; i < matrixA.length; i++) {

            // Traverse Columns
            for (int j = 0; j < matrixA[i].length; j++) {

                // Subtract Elements
                result[i][j] = matrixA[i][j] - matrixB[i][j];
            }
        }

        
        // Display Result Matrix
        System.out.println("\nResult Matrix:");

        // Traverse Rows
        for (int i = 0; i < result.length; i++) {

            // Traverse Columns
            for (int j = 0; j < result[i].length; j++) {

                // Display Element
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        /*
        Output:

        Matrix A:
        10 20 30
        40 50 60

        Matrix B:
        1 2 3
        4 5 6

        Result Matrix:
        9 18 27
        36 45 54
        */
    }
}