// ---------------- Varargs Method ----------------

/*

Definition:
-----------
Varargs (Variable Arguments) is a feature
in Java that allows a method to accept
a variable number of arguments.

Instead of creating multiple overloaded
methods, a single method can handle
different numbers of arguments.

Varargs was introduced in Java 5.

Syntax:
--------

returnType methodName(dataType... variableName) {

    // statements
}

Example:
--------

static int sum(int... numbers) {

    // logic
}

sum(10, 20);
sum(10, 20, 30);
sum(10, 20, 30, 40);

Characteristics:
----------------
1. Accepts multiple arguments.
2. Number of arguments can vary.
3. Simplifies code.
4. Reduces method overloading.
5. Internally treated as an array.

Visual Representation:
----------------------
sum(10, 20)
      |
      |
      └── numbers[]
            |
            └── [10, 20]

sum(10, 20, 30, 40)
      |
      |
      └── numbers[]
            |
            └── [10, 20, 30, 40]

Working:
--------

Method Call:
sum(10, 20, 30);

Internally Becomes:
int[] numbers = {10, 20, 30};

The method processes the array elements
one by one.

Rules:
------
1. Only one varargs parameter is allowed
   in a method.

2. Varargs parameter must be the last
   parameter in the method.

Valid:
------
show(String name, int... marks);

Invalid:
--------
show(int... marks, String name);

Advantages:
-----------
1. Flexible Method Calls
2. Less Code
3. Better Readability
4. Reduces Overloading
5. Easy Maintenance

Algorithm:
----------
1. Create a method using varargs.
2. Receive multiple arguments.
3. Store arguments internally as an array.
4. Traverse the array.
5. Perform required operation.
6. Return the result.

Time Complexity:
----------------
O(n)

Where n = Number of Arguments

Space Complexity:
-----------------
O(n)

Applications:
-------------

1. Calculator Programs
2. Utility Libraries
3. Logging Systems
4. Mathematical Operations
5. Real-World Software Development

*/

public class func13 {

    // Varargs Method
    static int sum(int... numbers) {

        // Store Total
        int total = 0;

        // Traverse Arguments
        for (int num : numbers) {
            total += num;
        }

        // Return Sum
        return total;
    }

    public static void main(String[] args) {

        // Call Method with Two Arguments
        System.out.println("Sum = " + sum(10, 20));

        // Call Method with Three Arguments
        System.out.println("Sum = " + sum(10, 20, 30));

        // Call Method with Five Arguments
        System.out.println("Sum = " + sum(10, 20, 30, 40, 50));

        /*
        Output:

        Sum = 30
        Sum = 60
        Sum = 150
        */
    }
}