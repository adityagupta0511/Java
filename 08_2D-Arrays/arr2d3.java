// ---------------- Important 2D Array Operations in Java ----------------

/*

Definition:

A 2D Array is an array of arrays.
It stores data in the form of rows and columns.

Example:

Matrix:
10 20 30
40 50 60
70 80 90

Important Operations:

1. Total Rows
2. Total Columns
3. Total Elements
4. Arrays.deepToString()
5. Traversal
6. Sum of Elements
7. Average of Elements
8. Maximum Element
9. Minimum Element

Arrays Method Used:
Arrays.deepToString()
-> Converts a complete 2D Array into String format.

Example Output:
[[10, 20, 30], [40, 50, 60], [70, 80, 90]]

Algorithm:
1. Create a 2D Array.
2. Display the matrix.
3. Find rows and columns.
4. Calculate total elements.
5. Traverse the matrix.
6. Calculate sum.
7. Calculate average.
8. Find maximum element.
9. Find minimum element.
10. Display all results.

Time Complexity:

Traversal           = O(rows × columns)
Sum                 = O(rows × columns)
Average             = O(rows × columns)
Maximum Element     = O(rows × columns)
Minimum Element     = O(rows × columns)

## Space Complexity:
O(1)

*/

import java.util.Arrays;

public class arr2d3 {
public static void main(String[] args) {

    // Create Matrix
    int[][] arr = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
    };

    // Display Matrix
    System.out.println("Original Matrix:");

    for (int i = 0; i < arr.length; i++) {

        for (int j = 0; j < arr[i].length; j++) {
            System.out.print(arr[i][j] + " ");
        }
        System.out.println();
    }

    // Total Rows
    int rows = arr.length;

    // Total Columns
    int columns = arr[0].length;

    // Display Rows
    System.out.println("\nTotal Rows:");
    System.out.println(rows);

    // Display Columns
    System.out.println("\nTotal Columns:");
    System.out.println(columns);

    // Calculate Total Elements
    int totalElements = rows * columns;

    // Display Total Elements
    System.out.println("\nTotal Elements:");
    System.out.println(totalElements);

    // Convert Matrix to String
    System.out.println("\nArrays.deepToString():");
    System.out.println(Arrays.deepToString(arr));

    // Store Sum
    int sum = 0;

    // Store Maximum
    int max = arr[0][0];

    // Store Minimum
    int min = arr[0][0];

    // Traverse Matrix
    for (int[] row : arr) {

        // Traverse Row
        for (int value : row) {

            // Add Element
            sum += value;

            // Update Maximum
            if (value > max) {
                max = value;
            }

            // Update Minimum
            if (value < min) {
                min = value;
            }
        }
    }

    // Calculate Average
    double average = (double) sum / totalElements;

    // Display Sum
    System.out.println("\nSum of Elements:");
    System.out.println(sum);

    // Display Average
    System.out.println("\nAverage of Elements:");
    System.out.println(average);

    // Display Maximum
    System.out.println("\nMaximum Element:");
    System.out.println(max);

    // Display Minimum
    System.out.println("\nMinimum Element:");
    System.out.println(min);

    /*
    Output:

    Original Matrix:

    10 20 30
    40 50 60
    70 80 90

    Total Rows:
    3

    Total Columns:
    3

    Total Elements:
    9

    Arrays.deepToString():

    [[10, 20, 30], [40, 50, 60], [70, 80, 90]]

    Sum of Elements:
    450

    Average of Elements:
    50.0

    Maximum Element:
    90

    Minimum Element:
    10
    */
}


}
