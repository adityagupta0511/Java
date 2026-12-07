// ---------------- Object in Java ----------------

/*

Definition:
-----------
An Object is a real-world entity that is
created from a Class.

A Class is a blueprint,
while an Object is an instance of that Class.

Object contains:

1. State (Data)
2. Behavior (Methods)

Example:
--------

Class  -> Student

Object -> student1

----------------------------------------------------------
Why Object is Needed?
----------------------------------------------------------

An Object allows us to access the
variables and methods of a Class.

Without an Object, non-static members
cannot be used.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

ClassName objectName = new ClassName();

Example:

Student student1 = new Student();

----------------------------------------------------------
Memory Allocation:
----------------------------------------------------------

new Keyword:
-------------
Creates memory for the Object
inside Heap Memory.

Object Reference:
-----------------
Stores the address of the Object.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Variables.
3. Create a Method.
4. Create an Object using new.
5. Assign Values.
6. Call Method using Object.
7. Display Output.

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
3. Employee Management System
4. Hospital Management System
5. E-Commerce Applications

*/

class Student {

    // Student Name
    String name;

    // Student Roll Number
    int rollNumber;

    // Display Student Details
    void display() {

        System.out.println("Student Name : " + name);
        System.out.println("Roll Number : " + rollNumber);
    }
}

public class oop2 {

    public static void main(String[] args) {

        // Create First Object
        Student student1 = new Student();

        // Assign Values
        student1.name = "Aditya";
        student1.rollNumber = 101;

        // Display Details
        student1.display();

        System.out.println();

        // Create Second Object
        Student student2 = new Student();

        // Assign Values
        student2.name = "Rahul";
        student2.rollNumber = 102;

        // Display Details
        student2.display();

        /*
        Output:

        Student Name : Aditya
        Roll Number : 101

        Student Name : Rahul
        Roll Number : 102

        */
    }
}