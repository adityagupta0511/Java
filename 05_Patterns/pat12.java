// ---------------- Floyd's Triangle ----------------

/*

Definition:
-----------
Floyd's Triangle is a number pattern in which numbers are 
printed continuously in increasing order row by row.

Example:
--------

1
2 3
4 5 6
7 8 9 10
11 12 13 14 15

Here:
Row 1 -> 1 Number
Row 2 -> 2 Numbers
Row 3 -> 3 Numbers
Row 4 -> 4 Numbers
Row 5 -> 5 Numbers

Logic:
------
1. Create a variable to store the current number.
2. Start the number from 1.
3. Outer loop controls rows.
4. Inner loop prints numbers.
5. Print the current number and increase it.
6. Number of values equals the row number.
7. Move to the next line after each row.

*/

public class pat12 {

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Starting number
        int num = 1;

        // Outer loop for rows
        for (int i = 1; i <= n; i++) {

            // Print numbers equal to row number
            for (int j = 1; j <= i; j++) {

                // Print current number
                System.out.print(num + " ");

                // Move to next number
                num++;
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

        1
        2 3
        4 5 6
        7 8 9 10
        11 12 13 14 15
        */
    }
}