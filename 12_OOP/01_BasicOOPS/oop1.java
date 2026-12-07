// ---------------- Class in Java ----------------

/*

Definition:
-----------
A Class is a blueprint or template
used to create Objects.

A Class contains:
1. Variables (Data Members)
2. Methods (Behaviors)

A Class does not occupy memory until
an Object is created.

Example:
--------

Class  -> Student

Variables:
-----------
name
rollNumber

Methods:
--------
display()

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class ClassName {

    // Variables

    // Methods

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------
1. Create a Class.
2. Declare Variables.
3. Create a Method.
4. Create an Object.
5. Assign Values.
6. Call Method.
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

    // Method to Display Details
    void display() {

        System.out.println("Student Name : " + name);
        System.out.println("Roll Number : " + rollNumber);
    }
}

public class oop1 {

    public static void main(String[] args) {

        // Create Object
        Student student1 = new Student();

        // Assign Values
        student1.name = "Aditya";
        student1.rollNumber = 101;

        // Call Method
        student1.display();

        /*
        Output:

        Student Name : Aditya
        Roll Number : 101

        */
    }
}