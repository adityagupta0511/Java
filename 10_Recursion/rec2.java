// ---------------- Direct Recursion ----------------

/*

Definition:
-----------
Direct Recursion occurs when a method
directly calls itself.

The recursive call is made inside the
same method.

It is the most common type of recursion
used in programming.

Syntax:
--------

returnType methodName(parameters) {

    // Base Case

    methodName(parameters);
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

Characteristics:
----------------

1. Method directly calls itself.
2. Must contain a Base Case.
3. Easy to understand and implement.
4. Most recursion problems use Direct Recursion.
5. Uses Call Stack for execution.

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

Working:
--------

print(5)

Step 1:
--------
Print 5

Call:

print(4)

Step 2:
--------
Print 4

Call:

print(3)

Step 3:
--------
Print 3

Call:

print(2)

Step 4:
--------
Print 2

Call:

print(1)

Step 5:
--------
Print 1

Call:

print(0)

Step 6:
--------
Base Case Reached

Recursion Stops

Advantages:
-----------

1. Easy to Write
2. Cleaner Code
3. Reduces Loop Complexity
4. Useful for DSA Problems
5. Helps Solve Problems Recursively

Disadvantages:
--------------

1. Uses Extra Memory
2. Function Call Overhead
3. Slower Than Loops
4. Risk of StackOverflowError
5. Difficult to Debug for Large Problems

Algorithm:
----------

1. Receive a value.
2. Check the Base Case.
3. If Base Case is true, stop recursion.
4. Perform the required task.
5. Call the same method again.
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
6. Backtracking Problems

*/

public class rec2 {

    // Direct Recursive Method
    static void print(int n) {

        // Base Case
        if (n == 0) {
            return;
        }

        // Display Current Value
        System.out.println(n);

        // Direct Recursive Call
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