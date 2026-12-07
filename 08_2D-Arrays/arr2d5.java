// ---------------- Row Sum and Column Sum in 2D Array ----------------
/* 

Definition:
Row Sum means the sum of all elements
present in a particular row.

Column Sum means the sum of all elements
present in a particular column.

Example:

Matrix:
1 2 3
4 5 6
7 8 9

Row Sum:
Row 1 = 6
Row 2 = 15
Row 3 = 24

Column Sum:
Column 1 = 12
Column 2 = 15
Column 3 = 18

Algorithm:

Row Sum:
1. Traverse each row.
2. Initialize sum = 0.
3. Add all elements of the current row.
4. Display row sum.

Column Sum:
1. Traverse each column.
2. Initialize sum = 0.
3. Add all elements of the current column.
4. Display column sum.

Time Complexity:
Row Sum = O(rows × columns)
Column Sum = O(rows × columns)

Space Complexity:
O(1)

*/

public class arr2d5 {
    public static void main(String[] args) {

        // Create Matrix
        int[][] arr = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        // Display Matrix
        System.out.println("Matrix:");

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        //---------------- Row Sum -----------------------

        System.out.println("\nRow Sum:");

        // Traverse Rows
        for (int i = 0; i < arr.length; i++) {

            // Store Row Sum
            int rowSum = 0;

            // Traverse Columns
            for (int j = 0; j < arr[i].length; j++) {

                // Add Element
                rowSum += arr[i][j];
            }

            // Display Row Sum
            System.out.println("Row " + (i + 1) + " = " + rowSum);
        }


        //------------------- Column Sum -------------------------
        
        System.out.println("\nColumn Sum:");

        // Traverse Columns
        for (int j = 0; j < arr[0].length; j++) {

            // Store Column Sum
            int columnSum = 0;

            // Traverse Rows
            for (int i = 0; i < arr.length; i++) {

                // Add Element
                columnSum += arr[i][j];
            }

            // Display Column Sum
            System.out.println("Column " + (j + 1) + " = " + columnSum);
        }

        /*
         * Output:
         * 
         * Matrix:
         * 1 2 3
         * 4 5 6
         * 7 8 9
         * 
         * Row Sum:
         * Row 1 = 6
         * Row 2 = 15
         * Row 3 = 24
         * 
         * Column Sum:
         * Column 1 = 12
         * Column 2 = 15
         * Column 3 = 18
         */
    }

}
