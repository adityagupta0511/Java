// ---------------- super Keyword in Java ----------------

/*

Definition:
-----------
super is a reference variable that refers
to the immediate Parent Class Object.

It is used to access Parent Class members
from the Child Class.

----------------------------------------------------------
Uses of super Keyword:
----------------------------------------------------------

1. Access Parent Class Variable
2. Access Parent Class Method
3. Call Parent Class Constructor

----------------------------------------------------------
1. Access Parent Class Variable
----------------------------------------------------------

Used when Parent and Child Classes
have variables with the same name.

Example:

super.name

----------------------------------------------------------
2. Access Parent Class Method
----------------------------------------------------------

Used when Parent and Child Classes
have methods with the same name.

Example:

super.display();

----------------------------------------------------------
3. Call Parent Class Constructor
----------------------------------------------------------

Used to call Parent Constructor.

Example:

super();

or

super(parameter);

----------------------------------------------------------
Why super Keyword is Needed?
----------------------------------------------------------

When Child Class and Parent Class
contain members with the same name.

super helps to access the Parent
Class version.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Child Class.
3. Use extends Keyword.
4. Use super Variable.
5. Use super Method.
6. Use super Constructor.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Constructor Chaining
2. Method Overriding
3. Access Parent Members
4. Banking Systems
5. Employee Management Systems

*/

class Person {

    // Parent Variable
    String name = "Parent Name";

    // Parent Constructor
    Person() {
        System.out.println("Parent Constructor");
    }

    // Parent Method
    void display() {
        System.out.println("Parent Method");
    }
}

class Student extends Person {

    // Child Variable
    String name = "Child Name";

    // Child Constructor
    Student() {

        super();

        System.out.println("Child Constructor");
    }

    // Child Method
    void show() {

        // Child Variable
        System.out.println("Child Name : " + name);

        // Parent Variable
        System.out.println("Parent Name : " + super.name);

        // Child Calling Parent Method
        super.display();
    }
}

public class oop27 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student();

        // Call Method
        student.show();

        /*
        Output:

        Parent Constructor
        Child Constructor

        Child Name : Child Name
        Parent Name : Parent Name

        Parent Method

        */
    }
}