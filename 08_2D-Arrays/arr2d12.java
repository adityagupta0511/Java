// ---------------- Identity Matrix in 2D Array ----------------

/*

Definition:
-----------
An Identity Matrix is a square matrix
in which:

1. All diagonal elements are 1.
2. All non-diagonal elements are 0.

Condition:
----------
A matrix must be a square matrix.
Rows = Columns

Example:
--------

Identity Matrix:
1 0 0
0 1 0
0 0 1

Diagonal Elements: 1 1 1
Non-Diagonal Elements: 0 0 0 0 0 0

Important Condition:
--------------------

For Identity Matrix:

if(i == j)
    element = 1

else
    element = 0

Algorithm:
----------
1. Create a square matrix.
2. Assume matrix is Identity.
3. Traverse the matrix.
4. Check diagonal elements.
5. Check non-diagonal elements.
6. If any condition fails:
      -> Not Identity Matrix.
7. Otherwise:
      -> Identity Matrix.

Time Complexity:
----------------
O(n²)

Space Complexity:
----------------
O(1)

Applications:
-------------
1. Matrix Mathematics
2. Computer Graphics
3. Machine Learning
4. Linear Algebra
5. Scientific Computing

*/

public class arr2d12 {
    public static void main(String[] args) {

        // Create Matrix
        int[][] arr = {
                {1, 0, 0},
                {0, 1, 0},
                {0, 0, 1}
        };

        // Assume Identity Matrix
        boolean isIdentity = true;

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

        //------------- Check Identity Matrix ----------------------
        
        // Traverse Rows
        for (int i = 0; i < arr.length; i++) {

            // Traverse Columns
            for (int j = 0; j < arr[i].length; j++) {

                // Check Diagonal Element
                if (i == j) {

                    // Diagonal Must Be 1
                    if (arr[i][j] != 1) {
                        isIdentity = false;
                    }
                }

                // Check Non-Diagonal Element
                else {

                    // Non-Diagonal Must Be 0
                    if (arr[i][j] != 0) {
                        isIdentity = false;
                    }
                }
            }
        }

    
        // Display Result
        if (isIdentity) {
            System.out.println("\nIdentity Matrix");
        }

        else {
            System.out.println("\nNot an Identity Matrix");
        }

        /*
        Output:

        Matrix:
        1 0 0
        0 1 0
        0 0 1

        Identity Matrix
        
        */
    }
}