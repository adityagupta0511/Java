// ---------------- Factorial Using Recursion ----------------

/*

Definition:
-----------
Factorial of a number is the product of
all positive integers from 1 to that number.

It is represented using the symbol (!).

Formula:
--------
n! = n × (n - 1)!

Examples:
---------

5! = 5 × 4 × 3 × 2 × 1 = 120
4! = 4 × 3 × 2 × 1 = 24
3! = 3 × 2 × 1 = 6

Special Cases:
--------------

0! = 1
1! = 1

Recursion Formula:
------------------
factorial(n) = n × factorial(n - 1)

Base Case:

factorial(0) = 1
factorial(1) = 1

Visual Representation:
----------------------
factorial(5)
5 × factorial(4)
5 × 4 × factorial(3)
5 × 4 × 3 × factorial(2)
5 × 4 × 3 × 2 × factorial(1)
5 × 4 × 3 × 2 × 1
= 120

Working:
--------

factorial(5)
= 5 × factorial(4)
= 5 × 4 × factorial(3)
= 5 × 4 × 3 × factorial(2)
= 5 × 4 × 3 × 2 × factorial(1)
= 5 × 4 × 3 × 2 × 1
= 120

Characteristics:
----------------
1. Uses Direct Recursion.
2. Has a Base Case.
3. Problem size decreases in each call.
4. Results are calculated while returning.
5. Common recursion example.

Algorithm:
----------
1. Receive a number n.
2. Check if n is 0 or 1.
3. If true, return 1.
4. Otherwise return:
      n × factorial(n - 1)
5. Continue until Base Case is reached.
6. Multiply values while returning.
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

Applications:
-------------
1. Mathematics
2. Permutations and Combinations
3. Probability Calculations
4. DSA Problems
5. Recursive Problem Solving

*/

public class rec5 {

    // Recursive Factorial Method
    static int factorial(int n) {

        // Base Case
        if (n == 0 || n == 1) {
            return 1;
        }

        // Recursive Case
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {

        // Calculate Factorial
        int result = factorial(5);

        // Display Result
        System.out.println("Factorial = " + result);

        /*
        Output:

        Factorial = 120
        */
    }
}