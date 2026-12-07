// ---------------- Parameterized Constructor in Java ----------------

/*

Definition:
-----------
A Parameterized Constructor is a Constructor
that accepts one or more parameters.

It is used to initialize Objects with
different values at the time of creation.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

ClassName(dataType variable) {

    // Initialization Code

}

Example:

Student(String name) {

    this.name = name;

}

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Accepts Parameters
2. Same Name as Class
3. No Return Type
4. Called Automatically
5. Initializes Objects with Custom Values

----------------------------------------------------------
Why Parameterized Constructor is Needed?
----------------------------------------------------------

Without Parameterized Constructor:
----------------------------------
Values must be assigned separately.

Example:
Student s = new Student();

s.name = "Aditya";
s.rollNumber = 101;

With Parameterized Constructor:
------------------------------
Values are assigned during Object Creation.

Example:
Student s = new Student("Aditya", 101);

----------------------------------------------------------
Advantages:
----------------------------------------------------------
1. Easy Initialization
2. Reduces Code
3. Improves Readability
4. Different Objects can have Different Values

----------------------------------------------------------
Algorithm:
----------------------------------------------------------
1. Create a Class.
2. Declare Variables.
3. Create Parameterized Constructor.
4. Pass Values during Object Creation.
5. Store Values in Variables.
6. Display Output.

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
4. Inventory Management
5. Hospital Management System

*/

class Student {

    // Instance Variables
    String name;
    int rollNumber;

    // Parameterized Constructor
    Student(String name, int rollNumber) {

        this.name = name;
        this.rollNumber = rollNumber;
    }

    // Display Details
    void display() {

        System.out.println("Name : " + name);
        System.out.println("Roll Number : " + rollNumber);
    }
}

public class oop9 {

    public static void main(String[] args) {

        // Create First Object
        Student student1 = new Student("Aditya", 101);

        // Create Second Object
        Student student2 = new Student("Rahul", 102);

        // Display Details
        student1.display();
        student2.display();

        /*
        Output:

        Name : Aditya
        Roll Number : 101

        Name : Rahul
        Roll Number : 102

        */
    }
}