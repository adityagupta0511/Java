// ---------------- Types of Methods (Void & Non-Void) ----------------

/*

Definition:
-----------
Methods in Java are mainly divided into
two types based on whether they return
a value or not.

Types:
------
1. Void Method
2. Non-Void Method

1. Void Method:
---------------
A Void Method performs a task but does
not return any value.

It uses the keyword:

void

Syntax:
--------

static void methodName() {

    // statements
}

Example:
--------

static void showMessage() {

    System.out.println("Hello");
}

2. Non-Void Method:
-------------------
A Non-Void Method performs a task and
returns a value to the caller.

It uses a return type such as:

int
double
char
boolean
String

Syntax:
--------

static returnType methodName() {

    return value;
}

Example:
--------

static int square(int n) {

    return n * n;
}

Difference Between Void and Non-Void:
-------------------------------------

Void Method:
------------
1. Does not return any value
2. Uses void keyword
3. Return statement is optional
4. Mainly used for displaying output

Non-Void Method:
----------------
1. Returns a value
2. Uses a data type as return type
3. Return statement is mandatory
4. Mainly used for calculations

Visual Representation:
----------------------

Void Method:

showMessage()
      |
      |
      └── Displays Message
            No Value Returned

Non-Void Method:

square(5)
      |
      |
      └── Returns 25

Algorithm:
----------

Void Method:
------------
1. Create a method using void keyword.
2. Write required statements inside it.
3. Call the method.
4. Method performs its task.
5. No value is returned.

Non-Void Method:
----------------
1. Create a method with a return type.
2. Perform required operation.
3. Return the result.
4. Call the method.
5. Store returned value in a variable.
6. Display the result.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Display Messages
2. Calculator Programs
3. Banking Systems
4. Student Management Systems
5. Scientific Calculations

*/

public class func3 {

    // Void Method
    static void showMessage() {

        // Display Message
        System.out.println("Welcome to Java");
    }

    // Non-Void Method
    static int square(int number) {

        // Return Square
        return number * number;
    }

    public static void main(String[] args) {

        // Call Void Method
        showMessage();

        // Call Non-Void Method
        int result = square(5);

        // Display Result
        System.out.println("Square = " + result);

        /*
        Output:

        Welcome to Java
        Square = 25
        */
    }
}