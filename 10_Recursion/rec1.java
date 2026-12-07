// ---------------- Introduction to Recursion ----------------

/*

Definition:
-----------
Recursion is a programming technique in
which a method calls itself to solve a
problem.

Instead of using loops, the method keeps
calling itself until a stopping condition
is reached.

Recursion breaks a large problem into
smaller subproblems of the same type.

Important Components:
---------------------

1. Base Case
------------
The condition that stops recursion.

Without a Base Case, recursion will
continue forever and cause:

StackOverflowError

2. Recursive Call
-----------------
The statement where a method calls itself.

Example:

print(n - 1);

Why Use Recursion?
------------------

1. Simplifies Complex Problems
2. Reduces Code Length
3. Useful for Tree and Graph Traversal
4. Used in Divide and Conquer Algorithms
5. Makes Some Problems Easier to Solve

Syntax:
--------

returnType methodName(parameters) {

    // Base Case

    // Recursive Call
    methodName();
}

Example:
--------

static void print(int n) {

    if (n == 0) {
        return;
    }

    System.out.println(n);

    print(n - 1);
}

Visual Representation:
----------------------

print(5)
   |
   └── print(4)
          |
          └── print(3)
                 |
                 └── print(2)
                        |
                        └── print(1)
                               |
                               └── print(0)
                                      |
                                      └── Stop

Execution Flow:
---------------

print(5)
   |
   ├── Print 5
   |
   └── print(4)
          |
          ├── Print 4
          |
          └── print(3)
                 |
                 ├── Print 3
                 |
                 └── print(2)
                        |
                        ├── Print 2
                        |
                        └── print(1)
                               |
                               ├── Print 1
                               |
                               └── print(0)

Base Case Reached

Advantages:
-----------
1. Cleaner Code
2. Easy Problem Breakdown
3. Useful for DSA
4. Suitable for Tree Problems
5. Supports Divide and Conquer

Disadvantages:
--------------
1. More Memory Usage
2. Function Call Overhead
3. Slower Than Loops
4. Risk of StackOverflowError
5. Harder to Debug

Algorithm:
----------
1. Receive input value.
2. Check the Base Case.
3. If Base Case is true, stop recursion.
4. Otherwise perform the required task.
5. Call the same method with a smaller problem.
6. Repeat until Base Case is reached.

Time Complexity:
----------------
O(n)

Where n = Number of Recursive Calls

Space Complexity:
-----------------
O(n)

Because each recursive call is stored
in the Call Stack.

Applications:
-------------
1. Factorial Calculation
2. Fibonacci Series
3. Binary Search
4. Tree Traversal
5. Graph Traversal
6. Divide and Conquer Algorithms
7. Dynamic Programming

*/

public class rec1 {

    // Recursive Method
    static void print(int n) {

        // Base Case
        if (n == 0) {
            return;
        }

        // Display Current Value
        System.out.println(n);

        // Recursive Call
        print(n - 1);
    }

    public static void main(String[] args) {

        // Call Method
        print(5);

        /*
        Output:

        5
        4
        3
        2
        1
        */
    }
}