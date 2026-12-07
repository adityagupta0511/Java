// ---------------- Method Without Parameters ----------------

/*

Definition:
-----------
A Method Without Parameters is a method
that does not receive any input values
from the caller.

Since no data is passed to the method,
the parentheses () remain empty.

Such methods are useful when a task
does not require external input.

Syntax:
--------

returnType methodName() {

    // statements
}

Example:
--------

static void greet() {

    System.out.println("Good Morning");
}

greet();

Characteristics:
----------------
1. Does not accept arguments.
2. Parentheses remain empty ().
3. Performs a fixed task.
4. Easy to create and use.

Visual Representation:
----------------------

greet()
   |
   |
   └── No Input Received
         |
         |
         └── Displays Message

Algorithm:
----------
1. Create a method without parameters.
2. Write the required statements inside it.
3. Call the method from main().
4. Method executes the task.
5. Control returns back to main().

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Display Welcome Messages
2. Menu Driven Programs
3. Fixed Calculations
4. System Information Display
5. Reusable Utility Functions

*/

public class func4 {

    // Method Without Parameters
    static void greet() {

        // Display Message
        System.out.println("Good Morning");
    }

    public static void main(String[] args) {

        // Call Method
        greet();

        /*
        Output:
        Good Morning
        */
    }
}