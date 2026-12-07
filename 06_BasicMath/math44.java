// ---------------- Tribonacci Series in Java ----------------

/*

Definition:
-----------
A Tribonacci Series is a sequence in which each number is 
the sum of the previous three numbers.

Series:
-------
0 1 1 2 4 7 13 24 44 81 ...

Formula:
--------
next = first + second + third

Examples:
----------
0 + 1 + 1 = 2
1 + 1 + 2 = 4
1 + 2 + 4 = 7
2 + 4 + 7 = 13

Logic:
------
Step 1:
Initialize first = 0,
second = 1,
third = 1.

Step 2:
Print first three numbers.

Step 3: Calculate next term.
next = first + second + third

Step 4: Update values.
first  = second
second = third
third  = next

Step 5: Repeat until required terms are printed.

*/

public class math44 {
    public static void main(String[] args) {

        // Number of Terms
        int n = 10;

        // First Three Tribonacci Numbers
        int first = 0;
        int second = 1;
        int third = 1;

        System.out.println("First " + n + " Tribonacci Numbers:");

        // Print First Three Terms
        System.out.print(first + " " + second + " " + third + " ");

        // Generate Remaining Terms
        for (int i = 4; i <= n; i++) {

            // Calculate Next Number
            int next = first + second + third;

            // Print Next Number
            System.out.print(next + " ");

            // Update Values
            first = second;
            second = third;
            third = next;
        }
    }
}