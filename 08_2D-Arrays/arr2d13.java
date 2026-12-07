// ---------------- Symmetric Matrix in 2D Array ----------------

/*

Definition:
-----------
A Symmetric Matrix is a square matrix
whose transpose is equal to itself.

In simple words:
Original Matrix = Transpose Matrix

Condition:
----------
matrix[i][j] == matrix[j][i]
for every valid index.

Example:

Matrix:
1 2 3
2 4 5
3 5 6

Transpose
1 2 3
2 4 5
3 5 6

Since both matrices are equal,
It is a Symmetric Matrix.

Non-Symmetric Matrix:
1 2 3
4 5 6
7 8 9

Transpose:
1 4 7
2 5 8
3 6 9

Both matrices are different.

Therefore:
Not a Symmetric Matrix.

Algorithm:
----------
1. Create a square matrix.
2. Assume matrix is symmetric.
3. Traverse the matrix.
4. Compare matrix[i][j]
   with matrix[j][i].
5. If any pair is not equal:
      -> Not Symmetric.
6. Otherwise:
      -> Symmetric Matrix.

Important Condition:
--------------------
matrix[i][j] == matrix[j][i]

Time Complexity:
----------------
O(n²)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Linear Algebra
2. Machine Learning
3. Graph Theory
4. Data Science
5. Scientific Computing

*/

public class arr2d13 {
    public static void main(String[] args) {

        // Create Matrix
        int[][] arr = {
                {1, 2, 3},
                {2, 4, 5},
                {3, 5, 6}
        };

        // Assume Symmetric
        boolean isSymmetric = true;

        // Display Matrix
        System.out.println("Matrix:");

        // Traverse Rows
        for (int i = 0; i < arr.length; i++) {

            // Traverse Columns
            for (int j = 0; j < arr[i].length; j++) {

                // Display Element
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
       
        //------------ Check Symmetric Matrix ---------------

        // Traverse Rows
        for (int i = 0; i < arr.length; i++) {

            // Traverse Columns
            for (int j = 0; j < arr[i].length; j++) {

                // Compare Elements
                if (arr[i][j] != arr[j][i]) {

                    // Not Symmetric
                    isSymmetric = false;
                    break;
                }
            }

            // Exit Outer Loop
            if (!isSymmetric) {
                break;
            }
        }

        
        // Display Result
        if (isSymmetric) {
            System.out.println("\nSymmetric Matrix");
        }

        else {
            System.out.println("\nNot a Symmetric Matrix");
        }

        /*
        Output:

        Matrix:
        1 2 3
        2 4 5
        3 5 6

        Symmetric Matrix
        */
    }
}