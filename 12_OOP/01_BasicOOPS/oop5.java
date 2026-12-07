// ---------------- Static Method in Java ----------------

/*

Definition:
-----------
A Static Method is a Method that belongs
to the Class rather than an Object.

A Static Method is declared using the
static keyword.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

static returnType methodName() {

    // Code

}

Example:

static void display() {

    System.out.println("Hello Java");

}

----------------------------------------------------------
Characteristics:
----------------------------------------------------------
1. Belongs to Class
2. Can be called without Object
3. Can access Static Variables directly
4. Cannot access Instance Variables directly
5. Cannot use this keyword

----------------------------------------------------------
Why Static Method is Needed?
----------------------------------------------------------

When a Method does not depend on
Object data, it can be declared static.

This saves memory and allows direct
access through the Class Name.

----------------------------------------------------------
Calling Static Method:
----------------------------------------------------------
ClassName.methodName();

Example:
Student.displayCollege();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------
1. Create a Class.
2. Declare Static Variable.
3. Create Static Method.
4. Call Static Method using Class Name.
5. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Utility Functions
2. Mathematical Operations
3. Common Business Logic
4. Helper Classes
5. Entry Point Method (main)

*/

class Student {

    // Static Variable
    static String college = "ABC College";

    // Static Method
    static void displayCollege() {
        System.out.println("College : " + college);
    }

    // Another Static Method
    static void welcome() {
        System.out.println("Welcome to Java");
    }
}

public class oop5 {

    public static void main(String[] args) {

        // Call Static Method using Class Name
        Student.displayCollege();
        Student.welcome();

        /*
        Output:

        College : ABC College
        Welcome to Java

        */
    }
}