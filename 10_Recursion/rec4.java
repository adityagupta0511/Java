// ---------------- Tail Recursion ----------------

/*

Definition:
-----------
Tail Recursion is a type of recursion in
which the recursive call is the last
statement executed in the method.

No processing is performed after the
recursive call returns.

In Tail Recursion, processing happens
before the recursive call.

Because processing occurs first, the
output usually appears in descending order.

Formula:
--------

Processing
     ↓
Recursive Call

Syntax:
--------

void methodName(int n) {

    if (baseCondition) {
        return;
    }

    // Processing

    methodName(n - 1);
}

Example:
--------

print(5)

Output:

5
4
3
2
1

Characteristics:
----------------

1. Recursive call occurs at the end.
2. No statement executes after recursion.
3. Processing happens before recursion.
4. Output is generally in descending order.
5. Opposite of Head Recursion.

Visual Representation:
----------------------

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

1. Easy to Understand
2. Useful for Sequential Processing
3. Cleaner Recursive Logic
4. Commonly Used in Recursion Problems
5. Easier to Convert into Loops

Disadvantages:
--------------

1. Extra Memory Usage
2. Function Call Overhead
3. Slower Than Iteration
4. Risk of StackOverflowError
5. Difficult for Large Inputs

Difference Between Head and Tail Recursion:
-------------------------------------------

Head Recursion:
---------------
1. Recursive Call First
2. Processing Later
3. Output Usually Ascending

Tail Recursion:
---------------
1. Processing First
2. Recursive Call Later
3. Output Usually Descending

Algorithm:
----------

1. Receive a value.
2. Check the Base Case.
3. Perform the required processing.
4. Call the same method with a smaller value.
5. Repeat until Base Case is reached.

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

1. Countdown Programs
2. Sequential Data Processing
3. Mathematical Computations
4. DSA Problem Solving
5. Recursive Algorithms

*/

public class rec4 {

    // Tail Recursive Method
    static void print(int n) {

        // Base Case
        if (n == 0) {
            return;
        }

        // Processing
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