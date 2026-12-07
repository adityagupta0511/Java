// ---------------- Head Recursion ----------------

/*

Definition:
-----------
Head Recursion is a type of recursion in
which the recursive call is made before
performing any processing.

In Head Recursion, the method first calls
itself and performs the remaining work
while returning from the recursive calls.

Because processing happens during the
return phase, the output usually appears
in ascending order.

Formula:
--------

Recursive Call
      ↓
Processing

Syntax:
--------

void methodName(int n) {

    if (baseCondition) {
        return;
    }

    methodName(n - 1);

    // Processing
}

Example:
--------

print(5)

Output:

1
2
3
4
5

Characteristics:
----------------

1. Recursive call occurs first.
2. Processing happens after recursion returns.
3. Output is generally in ascending order.
4. Uses Call Stack.
5. Opposite of Tail Recursion.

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

Returning Phase:
----------------

print(1) → Print 1

print(2) → Print 2

print(3) → Print 3

print(4) → Print 4

print(5) → Print 5

Working:
--------

print(5)

Calls:

print(5)
print(4)
print(3)
print(2)
print(1)
print(0)

Base Case Reached

Return Phase:

Print 1

Print 2

Print 3

Print 4

Print 5

Advantages:
-----------

1. Easy to Generate Ascending Output
2. Useful for Tree Traversal
3. Cleaner Recursive Logic
4. Useful in Divide and Conquer
5. Helps Understand Recursion Internals

Disadvantages:
--------------

1. Extra Memory Usage
2. Function Call Overhead
3. Slower Than Loops
4. Risk of StackOverflowError
5. Difficult for Large Inputs

Algorithm:
----------

1. Receive a value.
2. Check the Base Case.
3. Call the same method with a smaller value.
4. Continue until Base Case is reached.
5. While returning, perform processing.
6. Display the result.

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

1. Tree Traversal
2. Binary Tree Processing
3. Divide and Conquer Algorithms
4. Recursive Sorting Algorithms
5. DSA Problem Solving

*/

public class rec3 {

    // Head Recursive Method
    static void print(int n) {

        // Base Case
        if (n == 0) {
            return;
        }

        // Recursive Call First
        print(n - 1);

        // Processing After Return
        System.out.println(n);
    }

    public static void main(String[] args) {

        // Call Method
        print(5);

        /*
        Output:

        1
        2
        3
        4
        5
        */
    }
}