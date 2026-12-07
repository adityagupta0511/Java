// ---------------- Constructor Chaining in Java ----------------

/*

Definition:
-----------
Constructor Chaining is the process of
calling one Constructor from another
Constructor of the same Class.

This is done using the this() keyword.

----------------------------------------------------------
Why Constructor Chaining?
----------------------------------------------------------

1. Reduces Code Duplication
2. Reuses Existing Constructor Logic
3. Improves Readability
4. Makes Initialization Easier

----------------------------------------------------------
Syntax:
----------------------------------------------------------

this();

or

this(parameter1, parameter2);

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. this() is used to call another Constructor.
2. this() must be the first statement
   inside a Constructor.
3. Only one Constructor can be called
   using this().
4. Constructor Chaining occurs within
   the same Class.

----------------------------------------------------------
Flow:
----------------------------------------------------------

Constructor 1
      ↓
Constructor 2
      ↓
Constructor 3
      ↓
Object Initialized

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Multiple Constructors.
2. Use this() to call another Constructor.
3. Create Object.
4. Constructors execute in sequence.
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
2. Banking Applications
3. Employee Management
4. Inventory Systems
5. Object Initialization

*/

class Student {

    // Instance Variables
    String name;
    int rollNumber;

    // Constructor 1
    Student() {

        this("Unknown");
        System.out.println("Default Constructor");
    }

    // Constructor 2
    Student(String name) {

        this(name, 0);
        System.out.println("One Parameter Constructor");
    }

    // Constructor 3
    Student(String name, int rollNumber) {

        this.name = name;
        this.rollNumber = rollNumber;

        System.out.println("Two Parameter Constructor");
    }

    // Display Details
    void display() {

        System.out.println("Name : " + name);
        System.out.println("Roll Number : " + rollNumber);
    }
}

public class oop12 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student();
        student.display();

        /*
        Output:

        Two Parameter Constructor
        One Parameter Constructor
        Default Constructor

        Name : Unknown
        Roll Number : 0

        */
    }
}