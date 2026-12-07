// ---------------- Private Constructor in Java ----------------

/*

Definition:
-----------
A Private Constructor is a Constructor
declared using the private access modifier.

A Private Constructor cannot be accessed
outside its Class.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

private ClassName() {

    // Code

}

Example:

private Student() {

    System.out.println("Constructor Called");

}

----------------------------------------------------------
Why Private Constructor is Needed?
----------------------------------------------------------

To prevent Object Creation from
outside the Class.

It is mainly used in:

1. Singleton Class
2. Utility Class
3. Factory Design Pattern

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Accessible only inside the Class.
2. Cannot create Object outside Class.
3. Restricts Object Creation.
4. Improves Security.
5. Used in Design Patterns.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Constructor as private.
3. Create a Static Method.
4. Create Object inside Class.
5. Return Object.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Singleton Design Pattern
2. Utility Classes
3. Database Connection Classes
4. Logger Classes
5. Factory Classes

*/

class Student {

    // Private Constructor
    private Student() {
        System.out.println("Private Constructor Called");
    }

    // Static Method
    static Student createObject() {
        return new Student();
    }
}

public class oop14 {

    public static void main(String[] args) {

        // Create Object using Static Method
        Student student = Student.createObject();

        /*
        Output:

        Private Constructor Called

        */
    }
}