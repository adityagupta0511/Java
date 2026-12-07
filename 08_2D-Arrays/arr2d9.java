// ---------------- Matrix Multiplication in 2D Array ----------------

/*

Definition:
-----------
Matrix Multiplication means multiplying two
matrices and storing the result in a new matrix.

Condition:
----------
Number of Columns in First Matrix
must be equal to
Number of Rows in Second Matrix.

Formula:
--------

result[i][j] +=
matrixA[i][k] * matrixB[k][j]

Matrix Multiplication Rule:
---------------------------

Each element of the result matrix is obtained
by multiplying the elements of a row from the
first matrix with the elements of a column
from the second matrix and then adding them.

Example:
--------

Matrix A:
1 2
3 4

Matrix B:
5 6
7 8

Result Matrix:
19 22
43 50

Calculation:
------------
result[0][0] = (1 × 5) + (2 × 7) = 5 + 14 = 19
result[0][1] = (1 × 6) + (2 × 8) = 6 + 16 = 22

Algorithm:
----------
1. Create two matrices.
2. Create a result matrix.
3. Traverse rows of first matrix.
4. Traverse columns of second matrix.
5. Traverse common dimension.
6. Multiply corresponding elements.
7. Add the products.
8. Store result.
9. Display result matrix.

Time Complexity:
----------------
O(rows × columns × commonDimension)
For n × n Matrix: O(n³)

Space Complexity:
-----------------
O(rows × columns)

*/

public class arr2d9 {
    public static void main(String[] args) {

        // Create First Matrix
        int[][] matrixA = {
                {1, 2},
                {3, 4}
        };

        // Create Second Matrix
        int[][] matrixB = {
                {5, 6},
                {7, 8}
        };

        // Create Result Matrix
        int[][] result = new int[matrixA.length][matrixB[0].length];

        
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

        
        // Matrix Multiplication

        // Traverse Rows of Matrix A
        for (int i = 0; i < matrixA.length; i++) {

            // Traverse Columns of Matrix B
            for (int j = 0; j < matrixB[0].length; j++) {

                // Traverse Common Dimension
                for (int k = 0; k < matrixA[0].length; k++) {

                    // Multiply and Add
                    result[i][j] += matrixA[i][k] * matrixB[k][j];
                }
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
        1 2
        3 4

        Matrix B:
        5 6
        7 8

        Result Matrix:
        19 22
        43 50
        */
    }
}