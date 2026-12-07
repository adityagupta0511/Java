// ---------------- Maximum and Minimum Element in 2D Array ----------------

/*

Definition:
-----------
Maximum Element is the largest value
present in the matrix.

Minimum Element is the smallest value
present in the matrix.

Example:
--------

Matrix:
10 20 30
40 50 60
70 80 90

Maximum Element: 90
Minimum Element: 10

Algorithm:
----------
1. Create a matrix.
2. Assume first element as maximum.
3. Assume first element as minimum.
4. Traverse the matrix.
5. Compare each element with maximum.
6. Update maximum if larger value is found.
7. Compare each element with minimum.
8. Update minimum if smaller value is found.
9. Display maximum and minimum elements.

Time Complexity:
----------------
O(rows × columns)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Data Analysis
2. Statistics
3. Machine Learning
4. Image Processing
5. Matrix Operations

*/

public class arr2d11 {
    public static void main(String[] args) {

        // Create Matrix
        int[][] arr = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90}
        };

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

        // Assume First Element

        // Store Maximum
        int max = arr[0][0];

        // Store Minimum
        int min = arr[0][0];

       
        //--------------- Find Maximum and Minimum ----------------
       
        // Traverse Rows
        for (int i = 0; i < arr.length; i++) {

            // Traverse Columns
            for (int j = 0; j < arr[i].length; j++) {

                // Update Maximum
                if (arr[i][j] > max) {
                    max = arr[i][j];
                }

                // Update Minimum
                if (arr[i][j] < min) {
                    min = arr[i][j];
                }
            }
        }

        
        // Display Maximum Element
        
        System.out.println("\nMaximum Element:");
        System.out.println(max);

        // Display Minimum Element
        System.out.println("\nMinimum Element:");
        System.out.println(min);

        /*
        Output:

        Matrix:
        10 20 30
        40 50 60
        70 80 90

        Maximum Element: 90
        Minimum Element: 10

        */
    }
}