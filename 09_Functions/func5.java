// ---------------- Method With Parameters ----------------

/*

Definition:
-----------
A Method With Parameters is a method that
receives input values from the caller.

These input values are called Parameters.

Parameters make methods more flexible
because the same method can work with
different values.

Parameter:
----------
A parameter is a variable declared in
the method definition.

Argument:
---------
An argument is the actual value passed
to the method during the method call.

Example:
--------

greet("Aditya");

Here:
-----
name      → Parameter

"Aditya"  → Argument

Syntax:
--------

returnType methodName(dataType parameter) {

    // statements
}

Example:
--------

static void greet(String name) {

    System.out.println("Hello " + name);
}

greet("Aditya");

Characteristics:
----------------
1. Receives input values.
2. Makes methods reusable.
3. Can accept one or more parameters.
4. Different arguments can be passed
   during each method call.

Visual Representation:
----------------------

greet("Aditya")
        |
        |
        └── name = "Aditya"
                 |
                 |
                 └── Displays:
                     Hello Aditya

Algorithm:
----------
1. Create a method with parameters.
2. Declare parameter variables.
3. Pass arguments while calling the method.
4. Arguments are assigned to parameters.
5. Method performs the required task.
6. Display the result.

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
3. Student Management Systems
4. Employee Records
5. Dynamic User Input Processing

*/

public class func5 {

    // Method With Parameters
    static void greet(String name) {

        // Display Message
        System.out.println("Hello " + name);
    }

    public static void main(String[] args) {

        // Call Method with Argument
        greet("Aditya");

        /*
        Output:
        Hello Aditya
        */
    }
}