// ---------------- Jagged Array in Java ----------------

/*

Definition:
-----------
A Jagged Array is a 2D Array in which
each row can have a different number
of columns.

In a normal 2D Array: All rows have the same number of columns.

Example:
1 2 3
4 5 6
7 8 9
Every row contains 3 elements.

In a Jagged Array: Rows can have different sizes.

Example:
10 20
30 40 50
60
70 80 90 100

Row Sizes:
----------
Row 0 -> 2 Elements
Row 1 -> 3 Elements
Row 2 -> 1 Element
Row 3 -> 4 Elements

Why Called Jagged?
------------------
Because the rows have different lengths
and do not form a perfect rectangle.

Memory Representation:
----------------------

arr
 |
 |----> [10, 20]
 |
 |----> [30, 40, 50]
 |
 |----> [60]
 |
 |----> [70, 80, 90, 100]

Syntax:
--------
int[][] arr = {
    {10,20},
    {30,40,50},
    {60},
    {70,80,90,100}
};

Algorithm:
----------
1. Create a Jagged Array.
2. Store different numbers of elements
   in each row.
3. Traverse rows.
4. Traverse columns of each row.
5. Display all elements.

Time Complexity:
----------------
O(Total Elements)

Space Complexity:
----------------

O(Total Elements)

Applications:
-------------
1. Student Marks System
2. Monthly Sales Data
3. Dynamic Data Storage
4. Sparse Data Representation
5. Real World Tabular Data

*/

public class arr2d15 {
    public static void main(String[] args) {

        // Create Jagged Array
        int[][] arr = {
                {10, 20},
                {30, 40, 50},
                {60},
                {70, 80, 90, 100}
        };

        // Display Jagged Array
        System.out.println("Jagged Array:");

        // Traverse Rows
        for (int i = 0; i < arr.length; i++) {

            // Traverse Current Row
            for (int j = 0; j < arr[i].length; j++) {

                // Display Element
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        // Display Row Sizes
        System.out.println("\nNumber of Elements in Each Row:");

        // Traverse Rows
        for (int i = 0; i < arr.length; i++) {

            // Display Row Length
            System.out.println("Row " + i + " = " + arr[i].length + " Elements");
        }

        // Display Total Rows
        System.out.println("\nTotal Rows:");
        System.out.println(arr.length);

        /*
        Output:

        Jagged Array:
        10 20
        30 40 50
        60
        70 80 90 100

        Number of Elements in Each Row:
        Row 0 = 2 Elements
        Row 1 = 3 Elements
        Row 2 = 1 Element
        Row 3 = 4 Elements

        Total Rows: 4
        */
    }
}