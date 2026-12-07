// ---------------- Aggregation in Java ----------------

/*

Definition:
-----------
Aggregation is a special type of
HAS-A Relationship where one Class
contains a reference of another Class.

In Aggregation, both Objects can
exist independently.

----------------------------------------------------------
Meaning:
----------------------------------------------------------

One Object uses another Object,
but both can exist separately.

Example:

Department HAS-A Teacher

If Department is deleted,
Teacher can still exist.

----------------------------------------------------------
Why Aggregation is Needed?
----------------------------------------------------------

1. Code Reusability
2. Loose Coupling
3. Better Object Relationship
4. Real World Modeling
5. Independent Object Life Cycle

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. HAS-A Relationship
2. Weak Association
3. Objects are Independent
4. One Object uses another Object
5. Reusability of Objects

----------------------------------------------------------
Real Life Examples:
----------------------------------------------------------

Department HAS-A Teacher

School HAS-A Student

Library HAS-A Book

Company HAS-A Employee

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class A {

}

class B {

    A object;

    B(A object) {

        this.object = object;
    }
}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Teacher Class.
2. Create Department Class.
3. Pass Teacher Object.
4. Access Teacher Information.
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
2. Employee Management
3. School Management
4. Hospital Management
5. E-Commerce Applications

*/

class Teacher {

    // Instance Variable
    String name;

    // Constructor
    Teacher(String name) {
        this.name = name;
    }

    // Method
    void display() {
        System.out.println("Teacher : " + name);
    }
}

class Department {

    // Aggregation
    Teacher teacher;

    // Constructor
    Department(Teacher teacher) {
        this.teacher = teacher;
    }

    // Method
    void showDepartment() {

        System.out.println("Department Information");
        teacher.display();
    }
}

public class oop33 {

    public static void main(String[] args) {

        // Create Teacher Object
        Teacher teacher = new Teacher("Aditya");

        // Create Department Object
        Department department = new Department(teacher);

        // Call Method
        department.showDepartment();

        /*
        Output:

        Department Information
        Teacher : Aditya

        */
    }
}