// ---------------- Constructor in Java ----------------

/*

Definition:
-----------
A Constructor is a special member of a Class
that is used to initialize Objects.

A Constructor is automatically called
when an Object is created.

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Constructor name must be same as Class name.
2. Constructor does not have a return type.
3. Constructor is called automatically.
4. Used for Object Initialization.
5. A Class can have multiple Constructors.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class Student {

    Student() {

        // Constructor Body

    }
}

----------------------------------------------------------
Types of Constructors:
----------------------------------------------------------

1. Default Constructor
2. Parameterized Constructor

----------------------------------------------------------
1. Default Constructor
----------------------------------------------------------

A Constructor that does not accept
any parameters.

Example:

Student() {

    System.out.println("Object Created");

}

----------------------------------------------------------
2. Parameterized Constructor
----------------------------------------------------------

A Constructor that accepts parameters.

Example:

Student(String name, int rollNumber) {

    this.name = name;
    this.rollNumber = rollNumber;

}

----------------------------------------------------------
Why Constructor is Needed?
----------------------------------------------------------

Without Constructor:
--------------------
Values must be assigned separately.

With Constructor:
-----------------
Object gets initialized at creation time.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Variables.
3. Create Default Constructor.
4. Create Parameterized Constructor.
5. Create Objects.
6. Initialize Data.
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
3. Employee Management
4. E-Commerce Applications
5. Hospital Management System

*/

class Student {

    // Instance Variables
    String name;
    int rollNumber;

    // Default Constructor
    Student() {

        name = "Unknown";
        rollNumber = 0;

        System.out.println("Default Constructor Called");
    }

    // Parameterized Constructor
    Student(String name, int rollNumber) {

        this.name = name;
        this.rollNumber = rollNumber;

        System.out.println("Parameterized Constructor Called");
    }

    // Display Details
    void display() {

        System.out.println("Name : " + name);
        System.out.println("Roll Number : " + rollNumber);
    }
}

public class oop7 {

    public static void main(String[] args) {

        // Default Constructor Call
        Student student1 = new Student();
        student1.display();

        // Parameterized Constructor Call
        Student student2 = new Student("Aditya", 101);
        student2.display();

        /*
        Output:

        Default Constructor Called
        Name : Unknown
        Roll Number : 0

        Parameterized Constructor Called
        Name : Aditya
        Roll Number : 101

        */
    }
}