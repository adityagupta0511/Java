// ---------------- Fibonacci Series in Java ----------------

/*

Definition:
-----------
A Fibonacci Series is a sequence in which each number is 
the sum of the previous two numbers.

Series:
-------
0 1 1 2 3 5 8 13 21 34 ...

Formula:
--------
next = first + second

Examples:
----------
0 + 1 = 1
1 + 1 = 2
1 + 2 = 3
2 + 3 = 5
3 + 5 = 8

Logic:
------

Step 1: Initialize first = 0 and second = 1.
Step 2: Print first and second.

Step 3: Find next term.
next = first + second

Step 4: Update values.
first = second
second = next

Step 5: Repeat until required terms are printed.

*/

public class math43 {
    public static void main(String[] args) {

        // Number of Terms
        int n = 10;

        // First Two Fibonacci Numbers
        int first = 0;
        int second = 1;

        System.out.println("First " + n + " Fibonacci Numbers:");

        // Print First Two Terms
        System.out.print(first + " " + second + " ");

        // Generate Remaining Terms
        for (int i = 3; i <= n; i++) {

            // Calculate Next Number
            int next = first + second;

            // Print Next Number
            System.out.print(next + " ");

            // Update Values
            first = second;
            second = next;
        }
    }
}