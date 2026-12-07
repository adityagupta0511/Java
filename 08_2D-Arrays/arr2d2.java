// ---------------- Input and Output in 2D Array ----------------

/*

Definition:
-----------
Runtime Input means taking values from the user
while the program is executing.

A 2D Array Input means storing values in a matrix
(row and column format) at runtime.

A 2D Array Output means displaying the matrix
stored in memory.

Example:
--------

Input:
Enter Rows: 2
Enter Columns: 3

Enter Elements:
10 20 30
40 50 60

Output:
10 20 30
40 50 60

Scanner Methods Used:
---------------------
nextInt()
-> Used to take integer input.

Array Properties Used:
----------------------
arr.length
-> Returns total rows.

arr[i].length
-> Returns total columns of a row.

Loops Used:
-----------
1. Nested for Loop
   -> Used for Input and Output.

2. for-each Loop
   -> Used to access elements directly.

Syntax:
-------
for(int i = 0; i < arr.length; i++) {

    for(int j = 0; j < arr[i].length; j++) {

    }
}

Time Complexity:
----------------
Input  = O(rows × columns)
Output = O(rows × columns)

Space Complexity:
-----------------
O(rows × columns)

*/

import java.util.Scanner;

public class arr2d2 {
    public static void main(String[] args) {

        // Create Scanner Object 
        Scanner sc = new Scanner(System.in);

        //Input Number of Rows 
        System.out.print("Enter Number of Rows: ");
        int rows = sc.nextInt();

        // Input Number of Columns 
        System.out.print("Enter Number of Columns: ");
        int columns = sc.nextInt();

        //Create 2D Array 
        int[][] arr = new int[rows][columns];

        // Input Matrix Elements 
        System.out.println("\nEnter Matrix Elements:");

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                System.out.print("Enter Element [" + i + "][" + j + "] : ");
                arr[i][j] = sc.nextInt();
            }
        }

        //Display Matrix Using for Loop 
        System.out.println("\nMatrix (Using for Loop):");

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        //Display Matrix Using for-each Loop 
        System.out.println("\nMatrix (Using for-each Loop):");

        for (int[] row : arr) {

            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        //  Display Rows and Columns
        System.out.println("\nTotal Rows = " + arr.length);
        System.out.println("Total Columns = " + arr[0].length);

        // Close Scanner
        sc.close();
    }
}