// ---------------- Default Constructor in Java ----------------

/*

Definition:
-----------
A Default Constructor is a Constructor
that does not accept any parameters.

It initializes the Object with
default values.

A Default Constructor is automatically
provided by the Java Compiler only if
no Constructor is written in the Class.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

ClassName() {

    // Initialization Code

}

Example:

Student() {

    System.out.println("Object Created");

}

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. No Parameters
2. Same Name as Class
3. No Return Type
4. Called Automatically
5. Used for Initialization

----------------------------------------------------------
Compiler Generated Default Constructor
----------------------------------------------------------

If no Constructor is present:

class Student {

}

Compiler Internally Creates:

class Student {

    Student() {

    }
}

----------------------------------------------------------
Why Default Constructor is Needed?
----------------------------------------------------------

1. Initialize Objects
2. Set Default Values
3. Execute Startup Logic
4. Simplify Object Creation

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Create Default Constructor.
3. Create Object.
4. Constructor Executes Automatically.
5. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Student Management System
2. Banking System
3. Employee Management
4. Inventory System
5. Hospital Management System

*/

class Student {

    // Instance Variables
    String name;
    int rollNumber;

    // Default Constructor
    Student() {

        name = "Aditya";
        rollNumber = 101;

        System.out.println("Default Constructor Called");
    }

    // Display Details
    void display() {

        System.out.println("Name : " + name);
        System.out.println("Roll Number : " + rollNumber);
    }
}

public class oop8 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student();

        // Display Details
        student.display();

        /*
        Output:

        Default Constructor Called
        Name : Aditya
        Roll Number : 101

        */
    }
}