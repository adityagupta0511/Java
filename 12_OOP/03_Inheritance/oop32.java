// ---------------- Association in Java ----------------

/*

Definition:
-----------
Association is a relationship between
two separate Classes where one Object
uses or is connected to another Object.

Association represents a "uses-a"
relationship.

----------------------------------------------------------
Meaning:
----------------------------------------------------------

Two Objects are connected and can
communicate with each other.

Example:

Teacher ↔ Student

Customer ↔ Bank

Employee ↔ Department

----------------------------------------------------------
Types of Association:
----------------------------------------------------------

1. One-to-One
2. One-to-Many
3. Many-to-One
4. Many-to-Many

----------------------------------------------------------
Association vs Inheritance
----------------------------------------------------------

Inheritance:
------------
IS-A Relationship

Example:

Dog IS-A Animal

Association:
------------
Uses-A Relationship

Example:

Teacher uses Student

----------------------------------------------------------
Why Association is Needed?
----------------------------------------------------------

1. Real World Modeling
2. Object Communication
3. Better Program Structure
4. Code Reusability
5. Loose Coupling

----------------------------------------------------------
How Association is Created?
----------------------------------------------------------

By creating an Object reference of one
Class inside another Class.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Student Class.
2. Create Teacher Class.
3. Pass Student Object to Teacher.
4. Access Student Data.
5. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Systems
2. School Management
3. Hospital Management
4. Employee Management
5. E-Commerce Applications

*/

class Student {

    // Instance Variable
    String name;

    // Constructor
    Student(String name) {
        this.name = name;
    }
}

class Teacher {

    // Method Using Student Object
    void teach(Student student) {
        System.out.println( "Teaching Student : " + student.name);
    }
}

public class oop32 {

    public static void main(String[] args) {

        // Create Student Object
        Student student = new Student("Aditya");

        // Create Teacher Object
        Teacher teacher = new Teacher();

        // Association
        teacher.teach(student);

        /*
        Output:

        Teaching Student : Aditya

        */
    }
}