// ---------------- Method Overloading ----------------

/*

Definition:
-----------
Method Overloading means creating multiple
methods with the same name but different
parameter lists in the same class.

The compiler decides which method to call
based on the number, type, and order of
arguments passed.

Method Overloading is an example of:

Compile-Time Polymorphism

Syntax:
--------

returnType methodName(parameters) {

    // statements
}

returnType methodName(parameters) {

    // statements
}

Example:
--------

add(10, 20);
add(10, 20, 30);

Both methods have the same name but
different parameter lists.

Rules:
------

1. Method name must be the same.

2. Parameter list must be different.

Difference can be:
a) Number of Parameters
add(int a, int b)
add(int a, int b, int c)

b) Data Type of Parameters
show(int a)
show(double a)

c) Order of Parameters
display(int a, String b)
display(String b, int a)

Not Allowed:
------------
Changing only the return type does not
achieve Method Overloading.

Example:

int add(int a, int b)
double add(int a, int b)

Compiler Error

Visual Representation:
----------------------

add(10, 20)
      |
      |
      └── add(int, int)

add(10, 20, 30)
      |
      |
      └── add(int, int, int)

Working:
--------

Method Call:
add(10, 20);

Compiler finds:
add(int, int)

Method Call:
add(10, 20, 30);

Compiler finds:
add(int, int, int)

Advantages:
-----------
1. Improves Readability
2. Increases Flexibility
3. Promotes Code Reusability
4. Easy Maintenance
5. Reduces Method Name Complexity

Algorithm:
----------
1. Create multiple methods with the same name.
2. Use different parameter lists.
3. Call the method with arguments.
4. Compiler identifies the correct method.
5. Selected method executes.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Calculator Programs
2. Banking Systems
3. Mathematical Operations
4. Utility Libraries
5. Real-World Software Development

*/

public class func10 {

    // Method with Two Parameters
    static int add(int a, int b) {
        return a + b;
    }

    // Method with Three Parameters
    static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        // Call First Method
        System.out.println("Sum of Two Numbers = "
                + add(10, 20));

        // Call Second Method
        System.out.println("Sum of Three Numbers = "
                + add(10, 20, 30));

        /*
        Output:

        Sum of Two Numbers = 30
        Sum of Three Numbers = 60
        */
    }
}