// ---------------- Object Class Methods in Java ----------------

/*

Definition:
-----------
Object Class is the root Class of Java.

Every Class in Java directly or indirectly
inherits the Object Class.

Package:
--------
java.lang.Object

----------------------------------------------------------
Why Object Class?
----------------------------------------------------------

It provides common Methods that can be
used by all Java Objects.

----------------------------------------------------------
Important Methods:
----------------------------------------------------------

1. toString()
2. equals()
3. hashCode()
4. getClass()
5. clone()
6. finalize()

----------------------------------------------------------
Hierarchy:
----------------------------------------------------------

Object
   ↑
Student

Every Class automatically inherits
Object Class.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Class.
2. Create Object.
3. Call Object Class Methods.
4. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Object Comparison
2. Hashing
3. Debugging
4. Reflection
5. Object Cloning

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
}

public class oop55 {

    public static void main(String[] args) {

        // Create Object
        Student student =
                new Student(101, "Aditya");



        // toString()
        System.out.println(
                "toString() : "
                + student.toString()
        );



        // hashCode()
        System.out.println(
                "hashCode() : "
                + student.hashCode()
        );



        // getClass()
        System.out.println(
                "getClass() : "
                + student.getClass()
        );



        /*
        Output:

        toString() :
        Student@15db9742

        hashCode() :
        366712642

        getClass() :
        class Student

        */
    }
}