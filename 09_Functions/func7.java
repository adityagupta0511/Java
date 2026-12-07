// ---------------- Static Method ----------------

/*

Definition:
-----------
A Static Method is a method that belongs
to the class rather than an object.

Since it belongs to the class, it can be
called directly using the class name or
from another static method without creating
an object.

The static keyword is used to create a
Static Method.

Syntax:
--------

static returnType methodName() {

    // statements
}

Example:
--------

static void show() {

    System.out.println("Hello");
}

show();

Characteristics:
----------------
1. Belongs to the class.
2. Can be called without creating an object.
3. Memory efficient.
4. Shared by all objects of the class.
5. Can directly access static members.
6. Cannot directly access non-static members.

Visual Representation:
----------------------

Class
  |
  |
  └── Static Method
           |
           |
           └── Called Directly
                Without Object

Example:

show();

or

G.show();

Working:
--------

static void show() {

    System.out.println("Static Method");
}

show();

Here:
-----
1. Method belongs to the class.
2. No object is created.
3. Method executes directly.

Advantages:
-----------
1. Faster Access
2. Less Memory Usage
3. Easy to Call
4. Useful for Utility Methods
5. Shared Functionality

Algorithm:
----------
1. Create a method using static keyword.
2. Write the required statements.
3. Call the method directly.
4. Method executes its task.
5. Control returns to the caller.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Mathematical Calculations
2. Utility Functions
3. Helper Methods
4. Program Entry Point (main method)
5. Common Operations Shared by Objects

*/

public class func7 {

    // Static Method
    static void show() {

        // Display Message
        System.out.println("Static Method Called");
    }

    public static void main(String[] args) {

        // Call Static Method
        show();

        /*
        Output:
        Static Method Called
        */
    }
}