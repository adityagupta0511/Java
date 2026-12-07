// ---------------- Non-Static Method ----------------

/*

Definition:
-----------
A Non-Static Method is a method that belongs
to an object rather than the class.

To access a Non-Static Method, an object
of the class must be created.

A Non-Static Method is also known as:

1. Instance Method
2. Object Method

Unlike Static Methods, Non-Static Methods
can access both static and non-static members
of the class.

Syntax:
--------

returnType methodName() {

    // statements
}

Example:
--------

void display() {

    System.out.println("Hello");
}

H obj = new H();

obj.display();

Characteristics:
----------------
1. Belongs to an object.
2. Requires object creation.
3. Can access instance variables directly.
4. Can access static members directly.
5. Different objects can use the same method.

Visual Representation:
----------------------

Class H
   |
   |
   └── Object Creation
           |
           |
           └── obj.display()
                    |
                    |
                    └── Method Executes

Working:
--------

H obj = new H();

obj.display();

Here:
-----
1. An object is created.
2. The object calls the method.
3. The method executes for that object.
4. Control returns to the caller.

Advantages:
-----------
1. Works with Object Data.
2. Supports Encapsulation.
3. Useful in Real-World Applications.
4. Can Access Instance Variables.
5. Helps Achieve Object-Oriented Programming.

Difference from Static Method:
------------------------------

Static Method:
--------------
1. Belongs to Class
2. No Object Required
3. Called Directly

Non-Static Method:
------------------
1. Belongs to Object
2. Object Required
3. Called Using Object Reference

Algorithm:
----------
1. Create a Non-Static Method.
2. Create an object of the class.
3. Call the method using the object.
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
1. Student Management Systems
2. Banking Applications
3. Employee Management Systems
4. Inventory Systems
5. Real-World Object-Oriented Programs

*/

public class func8 {

    // Non-Static Method
    void display() {

        // Display Message
        System.out.println("Non-Static Method Called");
    }

    public static void main(String[] args) {

        // Create Object
        func8 obj = new func8();

        // Call Non-Static Method
        obj.display();

        /*
        Output:
        Non-Static Method Called
        */
    }
}