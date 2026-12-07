// ---------------- Sparse Matrix in 2D Array ----------------

/*

Definition:
-----------
A Sparse Matrix is a matrix in which
the number of zero elements is greater
than the number of non-zero elements.

Condition:
----------
Number of Zeros > Number of Non-Zeros

Example:
--------

Matrix:
0 0 3
0 0 0
5 0 0

Zeros     = 7
Non-Zeros = 2

Since: 7 > 2

Therefore:
Sparse Matrix

Non-Sparse Matrix:
1 2 3
4 0 6
7 8 9

Zeros     = 1
Non-Zeros = 8

Since: 1 < 8

Therefore:
Not a Sparse Matrix

Algorithm:
----------
1. Create a matrix.
2. Count zero elements.
3. Count non-zero elements.
4. Compare both counts.
5. If zeros > non-zeros:
      -> Sparse Matrix.
6. Otherwise:
      -> Not Sparse Matrix.

Formula:
---------

If:
Zero Count > Non-Zero Count
Then:
Sparse Matrix

Time Complexity:
----------------
O(rows × columns)

Space Complexity:
----------------
O(1)

Applications:
-------------
1. Data Compression
2. Graph Representation
3. Machine Learning
4. Scientific Computing
5. Large Matrix Storage

*/

public class arr2d14 {
    public static void main(String[] args) {

        // Create Matrix
        int[][] arr = {
                {0, 0, 3},
                {0, 0, 0},
                {5, 0, 0}
        };

        // Store Zero Count
        int zeroCount = 0;

        // Store Non-Zero Count
        int nonZeroCount = 0;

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

        // ------------ Count Zeros and Non-Zeros -----------

        // Traverse Rows
        for (int i = 0; i < arr.length; i++) {

            // Traverse Columns
            for (int j = 0; j < arr[i].length; j++) {

                // Check Zero
                if (arr[i][j] == 0) {

                    // Increase Zero Count
                    zeroCount++;
                } else {

                    // Increase Non-Zero Count
                    nonZeroCount++;
                }
            }
        }

        
        // Display Counts
        System.out.println("\nZero Elements:");
        System.out.println(zeroCount);

        System.out.println("\nNon-Zero Elements:");
        System.out.println(nonZeroCount);

        
        // Check Sparse Matrix

        if (zeroCount > nonZeroCount) {
            System.out.println("\nSparse Matrix");
        }

        else {
            System.out.println("\nNot a Sparse Matrix");
        }

        /*
        Output:

        Matrix:
        0 0 3
        0 0 0
        5 0 0

        Zero Elements: 7
        Non-Zero Elements: 2

        Sparse Matrix
        */
    }
}