// ---------------- this Keyword in Java ----------------

/*

Definition:
-----------
this is a reference variable that refers
to the current Object of a Class.

Whenever an Object calls a Method or
Constructor, Java automatically passes
the reference of that Object using this.

----------------------------------------------------------
Why this Keyword is Needed?
----------------------------------------------------------

When local variables and instance variables
have the same name, this is used to
differentiate them.

Example:

Student(String name) {

    this.name = name;

}

Here,

this.name -> Instance Variable
name      -> Local Variable

----------------------------------------------------------
Uses of this Keyword:
----------------------------------------------------------

1. Refer Current Object Variables
2. Call Current Class Methods
3. Call Current Class Constructor
4. Pass Current Object as Argument
5. Return Current Object

----------------------------------------------------------
1. Refer Current Object Variables
----------------------------------------------------------

Used when local and instance variables
have the same name.

Example:

this.name = name;

----------------------------------------------------------
2. Call Current Class Method
----------------------------------------------------------

Example:

this.display();

----------------------------------------------------------
3. Call Current Class Constructor
----------------------------------------------------------

Example:

this();

Used for Constructor Chaining.

----------------------------------------------------------
4. Pass Current Object as Argument
----------------------------------------------------------

Example:

show(this);

----------------------------------------------------------
5. Return Current Object
----------------------------------------------------------

Example:

return this;

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Instance Variables.
3. Create Constructor.
4. Use this Keyword.
5. Create Object.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Object Initialization
2. Constructor Chaining
3. Method Chaining
4. Passing Current Object
5. Fluent APIs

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

    // Current Class Method
    void display() {

        System.out.println("Name : " + this.name);
        System.out.println("Roll Number : " + this.rollNumber);
    }

    // Return Current Object
    Student getObject() {
        return this;
    }
}

public class oop13 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student("Aditya", 101);

        // Call Method
        student.display();


        // Return Current Object
        Student result = student.getObject();
        System.out.println("Same Object : " + (student == result));

        /*
        Output:

        Name : Aditya
        Roll Number : 101

        Same Object : true

        */
    }
}