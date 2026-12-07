// ---------------- Search Element in 2D Array ----------------

/*

Definition:

Searching means finding whether a particular
element exists in the matrix or not.

A 2D Array Search checks each element
row by row and column by column.

Example:

Matrix:
10 20 30
40 50 60
70 80 90

Search Element: 50

Output:
Element Found
Row    = 1
Column = 1

Algorithm:
1. Create a 2D Array.
2. Specify the element to search.
3. Traverse the matrix using nested loops.
4. Compare each element with the search key.
5. If matched:

   * Display row index.
   * Display column index.
   * Mark as found.
6. If not found:
   * Display "Element Not Found".

Note:
Array Indexing Starts From 0
Row Index: 0 1 2
Column Index: 0 1 2

Time Complexity:
Best Case  = O(1)
Worst Case = O(rows × columns)

Space Complexity:
O(1)

*/

public class arr2d4 {
public static void main(String[] args) {

    // Create Matrix
    int[][] arr = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
    };

    // Search Element
    int key = 50;

    // Search Status
    boolean found = false;

    // Display Matrix
    System.out.println("Matrix:");
    for (int i = 0; i < arr.length; i++) {

        for (int j = 0; j < arr[i].length; j++) {
            System.out.print(arr[i][j] + " ");
        }
        System.out.println();
    }

    // Display Search Element
    System.out.println("\nElement To Search:");
    System.out.println(key);

    // Traverse Rows
    for (int i = 0; i < arr.length; i++) {

        // Traverse Columns
        for (int j = 0; j < arr[i].length; j++) {

            // Compare Element
            if (arr[i][j] == key) {

                // Element Found
                found = true;

                // Display Result
                System.out.println("\nElement Found");
                System.out.println("Row = " + i);
                System.out.println("Column = " + j);

                // Exit Inner Loop
                break;
            }
        }

        // Exit Outer Loop
        if (found) {
            break;
        }
    }

    // Element Not Found
    if (!found) {
        System.out.println("\nElement Not Found");
    }

    /*
    Output:

    Matrix:

    10 20 30
    40 50 60
    70 80 90

    Element To Search:
    50

    Element Found

    Row = 1
    Column = 1
    */
}
}
