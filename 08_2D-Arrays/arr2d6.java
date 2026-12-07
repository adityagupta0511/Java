// ---------------- Diagonal Elements and Sum in 2D Array ----------------

/*

Definition:
A diagonal of a square matrix is a collection
of elements that extend from one corner of
the matrix to another corner.

Types of Diagonals:
1. Primary Diagonal
2. Secondary Diagonal

Example:

Matrix:
1 2 3
4 5 6
7 8 9

Primary Diagonal: 1 5 9
Condition: i == j
Primary Diagonal Sum: 1 + 5 + 9 = 15

Secondary Diagonal: 3 5 7
Condition: i + j == n - 1
Secondary Diagonal Sum: 3 + 5 + 7 = 15

Algorithm:
1. Create a square matrix.
2. Traverse the matrix.
3. Extract primary diagonal elements.
4. Calculate primary diagonal sum.
5. Extract secondary diagonal elements.
6. Calculate secondary diagonal sum.
7. Display results.

Important Conditions:

Primary Diagonal: arr[i][i]
Secondary Diagonal: arr[i][n - 1 - i]

Time Complexity: O(n)
Space Complexity: O(1)

*/

public class arr2d6 {
        public static void main(String[] args) {

        // Create Matrix
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        // Display Matrix
        System.out.println("Matrix:");

        for (int i = 0; i < arr.length; i++) {

                for (int j = 0; j < arr[i].length; j++) {
                     System.out.print(arr[i][j] + " ");
                }
                System.out.println();
        }

        // Store Primary Sum
        int primarySum = 0;

        // Store Secondary Sum
        int secondarySum = 0;

        
        //-------------- Primary Diagonal ----------------------

        System.out.println("\nPrimary Diagonal:");

        // Traverse Diagonal
        for (int i = 0; i < arr.length; i++) {

                // Display Element
                System.out.print(arr[i][i] + " ");

                // Add Element
                primarySum += arr[i][i];
        }

        // Display Primary Sum
        System.out.println("\nPrimary Diagonal Sum:");
        System.out.println(primarySum);

        
        //---------------- Secondary Diagonal ---------------------
        
        System.out.println("\nSecondary Diagonal:");

        // Traverse Diagonal
        for (int i = 0; i < arr.length; i++) {

                // Display Element
                System.out.print(arr[i][arr.length - 1 - i] + " ");

                // Add Element
                secondarySum += arr[i][arr.length - 1 - i];
        }

        // Display Secondary Sum
        System.out.println("\nSecondary Diagonal Sum:");
        System.out.println(secondarySum);

        /*
        Output:

        Matrix:

        1 2 3
        4 5 6
        7 8 9

        Primary Diagonal:

        1 5 9

        Primary Diagonal Sum:

        15

        Secondary Diagonal:

        3 5 7

        Secondary Diagonal Sum:

        15
        */
        }

}
