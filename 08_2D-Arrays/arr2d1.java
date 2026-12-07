// ---------------------- 2D Arrays in Java ----------------------

/*

Definition:
-----------
A 2D Array is an array of arrays.

It is used to store data in the form
of rows and columns.

Example:
--------
1 2 3
4 5 6
7 8 9

Rows    = 3
Columns = 3

Characteristics:
----------------
1. Fixed Size
2. Indexed Collection
3. Stores Similar Data Types
4. Represents Matrix Structure

Syntax:
-------
1. Declaration:
dataType[][] arrayName;

Example:
int[][] arr;

--------------------------------
2. Declaration + Memory Allocation:
dataType[][] arrayName = new dataType[rows][columns];

Example:
int[][] arr = new int[3][3];

--------------------------------
3. Declaration + Initialization:

int[][] arr = {
    {1,2,3},
    {4,5,6},
    {7,8,9}
};

*/

public class arr2d1 {
    public static void main(String[] args) {

        // ------------- 2D Array Initialization -------------

        int[][] arr = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90}
        };

        // ------------- Total Rows -------------

        System.out.println("Rows:");
        System.out.println(arr.length);


        // ------------- Total Columns -------------

        System.out.println("\nColumns:");
        System.out.println(arr[0].length);


        // ------------- Accessing Elements -------------

        System.out.println("\nElement at [1][2]:");
        System.out.println(arr[1][2]);
        

        // ------------- Traversing 2D Array -------------

        System.out.println("\n2D Array:");
        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}