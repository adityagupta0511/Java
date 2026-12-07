// ---------------- Nested for Loop in Java ----------------

/*

Definition:
-----------
A Nested for Loop is a for loop inside another for loop.

The outer loop controls the number of rows,
while the inner loop controls the number of columns.

Syntax:
-------

for(initialization1; condition1; update1) {

    for(initialization2; condition2; update2) {

        // code
    }
}

Working:
--------
1. Outer loop executes once.
2. Inner loop executes completely.
3. Outer loop moves to the next iteration.
4. Inner loop executes again completely.
5. Process continues until outer loop ends.

Formula:
---------
Total Iterations =
(Outer Loop Iterations) × (Inner Loop Iterations)

Example:
--------

Outer Loop = 4 times
Inner Loop = 3 times

Total Iterations = 4 × 3 = 12

*/

public class loop6 {

    public static void main(String[] args) {

        // Example 1 : Square Star Pattern

        System.out.println("Square Pattern:");

        for (int i = 1; i <= 4; i++) {

            for (int j = 1; j <= 4; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();



        // Example 2 : Right Triangle Pattern

        System.out.println("Right Triangle Pattern:");

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();



        // Example 3 : Number Triangle

        System.out.println("Number Triangle:");

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println();



        // Example 4 : Inverted Star Triangle

        System.out.println("Inverted Triangle:");

        for (int i = 5; i >= 1; i--) {

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();



        // Example 5 : Multiplication Table

        System.out.println("Multiplication Table:");

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
        System.out.println();



        // Example 6 : Coordinate System

        System.out.println("Coordinates:");

        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= 3; j++) {
                System.out.println("(" + i + "," + j + ")");
            }
        }

        System.out.println();


        
        // Example 7 : break in Nested Loop

        System.out.println("Break Example:");

        outer:

        for (int i = 1; i <= 3; i++) {

            for (int j = 1; j <= 3; j++) {

                if (i == 2 && j == 2) {
                    break outer;
                }
                System.out.println(i + "," + j);
            }
        }
    }
}