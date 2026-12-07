// ---------------- Pascal's Triangle Using nCr ----------------

/*

Definition:
-----------
Pascal's Triangle is a triangular arrangement of numbers where 
each value is obtained using the combination formula nCr.

Formula:
--------
nCr = n! / (r! × (n-r)!)

Example:
--------

          1
        1   1
      1   2   1
    1   3   3   1
  1   4   6   4   1

Row Values:

Row 0 -> 1
Row 1 -> 1 1
Row 2 -> 1 2 1
Row 3 -> 1 3 3 1
Row 4 -> 1 4 6 4 1

Logic:
------
1. Outer loop controls rows.
2. First inner loop prints spaces for alignment.
3. Second inner loop prints Pascal values.
4. Each value is calculated using nCr(i, j).
5. Move to the next line after each row.

*/

public class pat13 {
    
    // Method to Calculate nCr
    static long nCr(int n, int r) {

        // Store result
        long result = 1;

        // Calculate nCr value
        for (int i = 0; i < r; i++) {
            result = result * (n - i) / (i + 1);
        }

        return result;
    }

    public static void main(String[] args) {

        // Number of rows
        int n = 5;

        // Outer loop for rows
        for (int i = 0; i < n; i++) {

            // Print leading spaces
            for (int sp = 1; sp <= n - i; sp++) {
                System.out.print("  ");
            }

            // Print Pascal values
            for (int j = 0; j <= i; j++) {

                // Calculate and print nCr
                System.out.printf("%-4d", nCr(i, j));
            }

            // Move to next line
            System.out.println();
        }

        /*
        Output:

                  1
                1   1
              1   2   1
            1   3   3   1
          1   4   6   4   1
        */
    }
}