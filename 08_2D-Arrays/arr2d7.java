// ---------------- Matrix Addition in 2D Array ----------------

/*

Definition:
-----------
Matrix Addition means adding the corresponding
elements of two matrices.

Condition:
----------
Both matrices must have the same number
of rows and columns.

Formula:
--------
result[i][j] = matrix1[i][j] + matrix2[i][j]

Example:
--------

Matrix A:
1 2 3
4 5 6

Matrix B:
7 8 9
1 2 3

Result Matrix:
8 10 12
5  7  9

Algorithm:
----------
1. Create two matrices.
2. Create a result matrix of the same size.
3. Traverse both matrices using nested loops.
4. Add corresponding elements.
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
1. Computer Graphics
2. Game Development
3. Data Science
4. Scientific Calculations
5. Machine Learning

*/

public class arr2d7 {
    public static void main(String[] args) {

        // Create First Matrix
        int[][] matrixA = {
                {1, 2, 3},
                {4, 5, 6}
        };

        // Create Second Matrix
        int[][] matrixB = {
                {7, 8, 9},
                {1, 2, 3}
        };

        // Create Result Matrix
        int[][] result = new int[matrixA.length][matrixA[0].length];

        
        // Display First Matrix
        System.out.println("Matrix A:");

        for (int i = 0; i < matrixA.length; i++) {

            for (int j = 0; j < matrixA[i].length; j++) {
                System.out.print(matrixA[i][j] + " ");
            }
            System.out.println();
        }
 
        // Display Second Matrix
        System.out.println("\nMatrix B:");

        for (int i = 0; i < matrixB.length; i++) {

            for (int j = 0; j < matrixB[i].length; j++) {
                System.out.print(matrixB[i][j] + " ");
            }
            System.out.println();
        }

        // Matrix Addition
        for (int i = 0; i < matrixA.length; i++) {

            // Traverse Columns
            for (int j = 0; j < matrixA[i].length; j++) {

                // Add Elements
                result[i][j] = matrixA[i][j] + matrixB[i][j];
            }
        }

       
        // Display Result Matrix
        System.out.println("\nResult Matrix:");

        for (int i = 0; i < result.length; i++) {

            for (int j = 0; j < result[i].length; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        /*
        Output:

        Matrix A:
        1 2 3
        4 5 6

        Matrix B:
        7 8 9
        1 2 3

        Result Matrix:
        8 10 12
        5 7 9
        
        */
    }
}