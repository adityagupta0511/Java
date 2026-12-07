// ---------------- Copy Constructor in Java ----------------

/*

Definition:
-----------
A Copy Constructor is a Constructor that
creates a new Object by copying the data
from another Object of the same Class.

Java does not provide a built-in Copy
Constructor like C++.

We create it manually.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

ClassName(ClassName obj) {

    // Copy Data

}

Example:

Student(Student obj) {

    name = obj.name;
    rollNumber = obj.rollNumber;

}

----------------------------------------------------------
Why Copy Constructor?
----------------------------------------------------------

To create a duplicate Object with the
same values as an existing Object.

Without Copy Constructor:
-------------------------

Student s2 = s1;

Only Reference is copied.

Both References point to the same Object.

With Copy Constructor:
----------------------

Student s2 = new Student(s1);

A new Object is created with copied data.

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Creates Independent Objects
2. Prevents Data Modification Issues
3. Easy Object Duplication
4. Improves Data Safety

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Variables.
3. Create Parameterized Constructor.
4. Create Copy Constructor.
5. Create First Object.
6. Create Second Object using Copy Constructor.
7. Display Both Objects.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Where n = Number of Variables Copied

Applications:
-------------
1. Student Management System
2. Banking Applications
3. Employee Management
4. Inventory Systems
5. Object Cloning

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

    // Copy Constructor
    Student(Student obj) {

        name = obj.name;
        rollNumber = obj.rollNumber;
    }

    // Display Details
    void display() {

        System.out.println("Name : " + name);
        System.out.println("Roll Number : " + rollNumber);
    }
}

public class oop11 {

    public static void main(String[] args) {

        // Original Object
        Student student1 = new Student("Aditya", 101);

        // Copy Object
        Student student2 = new Student(student1);

        System.out.println("Original Object");
        student1.display();

        System.out.println("Copied Object");
        student2.display();

        /*
        Output:

        Original Object
        Name : Aditya
        Roll Number : 101

        Copied Object
        Name : Aditya
        Roll Number : 101

        */
    }
}