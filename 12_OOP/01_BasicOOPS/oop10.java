// ---------------- Constructor Overloading in Java ----------------

/*

Definition:
-----------
Constructor Overloading means creating
multiple Constructors in the same Class
with different parameter lists.

The Constructor name remains the same,
but the number or type of parameters
must be different.

----------------------------------------------------------
Why Constructor Overloading?
----------------------------------------------------------

It allows Objects to be initialized
in different ways.

Example:

Student s1 = new Student();
Student s2 = new Student("Aditya");
Student s3 = new Student("Aditya", 101);

----------------------------------------------------------
Rules:
----------------------------------------------------------
1. Constructor name must be same as Class name.
2. Parameter list must be different.
3. Return type is not allowed.
4. Constructors can have different
   number of parameters.
5. Constructors can have different
   data types of parameters.

----------------------------------------------------------
Types of Overloading:
----------------------------------------------------------

1. Different Number of Parameters

Student()
Student(String name)
Student(String name, int rollNumber)

2. Different Data Types

Student(int id)
Student(String name)

----------------------------------------------------------
Advantages:
----------------------------------------------------------
1. Flexible Object Creation
2. Easy Initialization
3. Better Readability
4. Reduces Code

----------------------------------------------------------
Algorithm:
----------------------------------------------------------
1. Create a Class.
2. Declare Variables.
3. Create Multiple Constructors.
4. Create Objects using Different Constructors.
5. Display Values.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Student Management System
2. Banking Applications
3. Employee Management
4. E-Commerce Systems
5. Hospital Management

*/

class Student {

    // Instance Variables
    String name;
    int rollNumber;

    // Constructor 1
    Student() {

        name = "Unknown";
        rollNumber = 0;
    }

    // Constructor 2
    Student(String name) {

        this.name = name;
        rollNumber = 0;
    }

    // Constructor 3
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

public class oop10 {

    public static void main(String[] args) {

        // Object using Default Constructor
        Student student1 = new Student();

        // Object using One Parameter Constructor
        Student student2 = new Student("Aditya");

        // Object using Two Parameter Constructor
        Student student3 = new Student("Rahul", 101);

        System.out.println("Student 1");

        student1.display();

        System.out.println();

        System.out.println("Student 2");

        student2.display();

        System.out.println();

        System.out.println("Student 3");

        student3.display();

        /*
        Output:

        Student 1
        Name : Unknown
        Roll Number : 0

        Student 2
        Name : Aditya
        Roll Number : 0

        Student 3
        Name : Rahul
        Roll Number : 101

        */
    }
}