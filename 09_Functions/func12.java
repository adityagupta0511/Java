// ---------------- Call By Value ----------------

/*

Definition:
-----------
Java uses Call By Value for passing arguments
to methods.

In Call By Value, a copy of the variable's
value is passed to the method.

The original variable remains unchanged
because the method works on the copied value.

Meaning:
--------

Original Variable
        |
        |
        └── Copy Created
                  |
                  |
                  └── Passed to Method

Any changes made inside the method affect
only the copy, not the original variable.

Syntax:
--------

methodName(variable);

Example:

int a = 10;
change(a);

Here:
-----
a = 10

A copy of 10 is passed to the method.

Characteristics:
----------------
1. Java always uses Call By Value.
2. A copy of the value is passed.
3. Original variable remains unchanged.
4. Changes inside the method affect only
   the local copy.
5. Safer because original data is protected.

Visual Representation:
----------------------
a = 10
  |
  |
  └── Copy of 10
          |
          |
          └── Passed to change()
                   |
                   |
                   └── Changed to 100

Original Value:
---------------
10

Copied Value:
-------------
100

Working:
--------

Before Method Call:
a = 10

Method Receives:
x = 10

Inside Method:
x = 100

After Method Ends:
a = 10

The original variable remains unchanged.

Advantages:
----------
1. Data Safety
2. Predictable Behavior
3. Easy Debugging
4. Prevents Accidental Changes
5. Improves Program Reliability

Algorithm:
----------
1. Create a variable.
2. Pass the variable to a method.
3. A copy of the value is created.
4. Method receives the copied value.
5. Modify the copied value.
6. Original variable remains unchanged.
7. Display the results.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Function Calls
2. Mathematical Calculations
3. Banking Systems
4. Data Processing Programs
5. General Java Programming

*/

public class func12 {

    // Method Receives Copy of Value
    static void change(int x) {

        // Change Copied Value
        x = 100;

        // Display Local Value
        System.out.println("Inside Method = " + x);
    }

    public static void main(String[] args) {

        // Original Variable
        int a = 10;

        // Display Original Value
        System.out.println("Before Method Call = " + a);

        // Call Method
        change(a);

        // Original Value Remains Same
        System.out.println("After Method Call = " + a);

        /*
        Output:

        Before Method Call = 10
        Inside Method = 100
        After Method Call = 10
        */
    }
}