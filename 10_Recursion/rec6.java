// ---------------- Fibonacci Using Recursion ----------------

/*

Definition:
-----------
The Fibonacci Series is a sequence in which
each number is the sum of the previous two
numbers.

The series starts with:

0 and 1

Formula:
--------
F(n) = F(n - 1) + F(n - 2)

Fibonacci Series:
-----------------
0 1 1 2 3 5 8 13 21 34 ...

Positions:
----------

F(0) = 0
F(1) = 1
F(2) = 1
F(3) = 2
F(4) = 3
F(5) = 5
F(6) = 8

Example:
--------
fib(6)

Output:
8

Recursion Formula:
------------------
fib(n) = fib(n - 1) + fib(n - 2)

Base Cases:

fib(0) = 0
fib(1) = 1

Visual Representation:
----------------------

fib(6)

                fib(6)
               /      \
          fib(5)      fib(4)
          /   \        /   \
     fib(4) fib(3) fib(3) fib(2)
       ...
       
Final Answer = 8

Working:
--------

fib(6)
= fib(5) + fib(4)
= (5) + (3)
= 8

Recursive Breakdown:
--------------------

fib(6)
= fib(5) + fib(4)
= [fib(4) + fib(3)] + [fib(3) + fib(2)]
= [3 + 2] + [2 + 1]
= 5 + 3
= 8

Characteristics:
----------------
1. Uses Direct Recursion.
2. Contains Multiple Recursive Calls.
3. Has Two Base Cases.
4. Problem size decreases in each call.
5. Common DSA Recursion Problem.

Algorithm:
----------
1. Receive a number n.
2. Check if n is 0 or 1.
3. If true, return n.
4. Otherwise return:
      fib(n - 1) + fib(n - 2)
5. Continue until Base Cases are reached.
6. Add returned values.
7. Return the final result.

Time Complexity:
----------------
O(2ⁿ)

Because each call creates two
new recursive calls.

Space Complexity:
-----------------
O(n)

Due to the recursion call stack.

Advantages:
-----------
1. Easy to Understand
2. Demonstrates Recursion Clearly
3. Useful for Learning Recursion
4. Foundation for Dynamic Programming
5. Important DSA Concept

Disadvantages:
--------------
1. Repeated Calculations
2. Inefficient for Large Inputs
3. High Time Complexity
4. Uses Extra Memory
5. Slower Than Iterative Solution

Applications:
-------------
1. Dynamic Programming
2. Algorithm Design
3. Mathematical Modeling
4. Financial Analysis
5. DSA Problem Solving

*/

public class rec6 {

    // Recursive Fibonacci Method
    static int fib(int n) {

        // Base Cases
        if (n == 0 || n == 1) {
            return n;
        }

        // Recursive Case
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {

        // Calculate Fibonacci Number
        int result = fib(6);

        // Display Result
        System.out.println("Fibonacci Number = " + result);

        /*
        Output:

        Fibonacci Number = 8
        */
    }
}