// ---------------- Sum of N Numbers Using Recursion ----------------

/*

Definition:
-----------
Sum of N Numbers means finding the total
of all natural numbers from 1 to n using
recursion.

Instead of using loops, the method calls
itself repeatedly until the Base Case is
reached.

Formula:
--------
Sum(n) = n + Sum(n - 1)

Examples:
---------

Sum(5) = 5 + 4 + 3 + 2 + 1 = 15
Sum(4) = 4 + 3 + 2 + 1 = 10
Sum(3) = 3 + 2 + 1 = 6

Base Case:
----------
Sum(0) = 0

Recursion Formula:
------------------
sum(n) = n + sum(n - 1)

Visual Representation:
----------------------

sum(5) 
=5 + sum(4)
= 5 + 4 + sum(3)
= 5 + 4 + 3 + sum(2)
= 5 + 4 + 3 + 2 + sum(1)
= 5 + 4 + 3 + 2 + 1 + sum(0)
= 5 + 4 + 3 + 2 + 1 + 0
= 15

Working:
--------

sum(5) = 5 + sum(4)
= 5 + 4 + sum(3)
= 5 + 4 + 3 + sum(2)
= 5 + 4 + 3 + 2 + sum(1)
= 5 + 4 + 3 + 2 + 1 + sum(0)
= 15

Characteristics:
----------------
1. Uses Direct Recursion.
2. Has a Base Case.
3. Problem size decreases in each call.
4. Results are calculated while returning.
5. Simple and Important Recursion Problem.

Algorithm:
----------
1. Receive a number n.
2. Check if n is 0.
3. If true, return 0.
4. Otherwise return:
      n + sum(n - 1)
5. Continue until Base Case is reached.
6. Add values while returning.
7. Return the final result.

Time Complexity:
----------------
O(n)

Where n = Number of Recursive Calls

Space Complexity:
-----------------
O(n)

Because recursive calls are stored
in the Call Stack.

Advantages:
-----------
1. Easy to Understand
2. Simple Recursive Logic
3. Good for Learning Recursion
4. Reduces Loop Usage
5. Demonstrates Problem Breakdown

Applications:
------------
1. Mathematical Calculations
2. DSA Learning
3. Recursive Problem Solving
4. Algorithm Design
5. Academic Programming Problems

*/

public class rec7 {

    // Recursive Sum Method
    static int sum(int n) {

        // Base Case
        if (n == 0) {
            return 0;
        }

        // Recursive Case
        return n + sum(n - 1);
    }

    public static void main(String[] args) {

        // Calculate Sum
        int result = sum(5);

        // Display Result
        System.out.println("Sum = " + result);

        /*
        Output:

        Sum = 15
        */
    }
}