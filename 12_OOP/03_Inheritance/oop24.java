// ---------------- Single Inheritance in Java ----------------

/*

Definition:
-----------
Single Inheritance is a type of Inheritance
in which one Child Class inherits from
one Parent Class.

----------------------------------------------------------
Structure:
----------------------------------------------------------

Parent Class
      ↑
Child Class

Only one Parent Class is involved.

----------------------------------------------------------
Real Life Example:
----------------------------------------------------------

Person
   ↑
Student

Person Properties:
------------------
name
display()

Student Properties:
-------------------
rollNumber
study()

Student can use:

1. Person Members
2. Student Members

----------------------------------------------------------
Why Single Inheritance is Needed?
----------------------------------------------------------

1. Code Reusability
2. Reduces Duplicate Code
3. Easy Maintenance
4. Better Organization
5. Improves Readability

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class Parent {

}

class Child extends Parent {

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Child Class.
3. Use extends Keyword.
4. Create Child Object.
5. Access Parent Members.
6. Access Child Members.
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
2. Banking Systems
3. Employee Management
4. Hospital Management
5. School Management

*/

class Person {

    // Parent Variable
    String name = "Aditya";

    // Parent Method
    void displayName() {
        System.out.println("Name : " + name);
    }
}

class Student extends Person {

    // Child Variable
    int rollNumber = 101;

    // Child Method
    void displayRollNumber() {
        System.out.println("Roll Number : " + rollNumber);
    }
}

public class oop24 {

    public static void main(String[] args) {

        // Create Child Object
        Student student = new Student();

        // Parent Method
        student.displayName();

        // Child Method
        student.displayRollNumber();

        /*
        Output:

        Name : Aditya
        Roll Number : 101

        */
    }
}