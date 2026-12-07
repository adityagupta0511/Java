// ---------------- toString() Method in Java ----------------

/*

Definition:
-----------
toString() is a Method of the Object Class.

It is used to return the String
representation of an Object.

Package:
--------
java.lang.Object

----------------------------------------------------------
Default Behavior:
----------------------------------------------------------

When an Object is printed directly,
Java automatically calls toString().

Default Format:

ClassName@HashCode

Example:

Student@15db9742

----------------------------------------------------------
Why Override toString()?
----------------------------------------------------------

The default output is not user-friendly.

By overriding toString(), we can display
meaningful Object information.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

@Override
public String toString() {

    return "Custom Output";
}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Class.
2. Create Variables.
3. Override toString().
4. Create Object.
5. Print Object.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Debugging
2. Logging
3. Object Display
4. Printing Object Data
5. Enterprise Applications

*/

class Student {

    // Instance Variables
    int id;
    String name;

    // Constructor
    Student(int id, String name) {

        this.id = id;
        this.name = name;
    }

    // Override toString()
    @Override
    public String toString() {

        return "Student ID : " + id
                + ", Name : " + name;
    }
}

public class oop56 {

    public static void main(String[] args) {

        // Create Object
        Student student =
                new Student(101, "Aditya");

        // Automatically Calls toString()
        System.out.println(student);

        /*
        Output:

        Student ID : 101,
        Name : Aditya

        */
    }
}