// ---------------- getClass() Method in Java ----------------

/*

Definition:
-----------
getClass() is a Method of the Object Class.

It returns the Runtime Class Information
of an Object.

Package:
--------
java.lang.Object

Return Type:
------------
Class

----------------------------------------------------------
Why getClass()?
----------------------------------------------------------

Sometimes we need information about
an Object's Class during Runtime.

getClass() provides:

1. Class Name
2. Package Name
3. Class Metadata

----------------------------------------------------------
Syntax:
----------------------------------------------------------

object.getClass();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Class.
2. Create Object.
3. Call getClass().
4. Display Class Information.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Reflection API
2. Framework Development
3. Debugging
4. Runtime Inspection
5. Enterprise Applications

*/

class Student {

    int id;
    String name;

    Student(int id, String name) {

        this.id = id;
        this.name = name;
    }
}

public class oop59 {

    public static void main(String[] args) {

        // Create Object
        Student student =
                new Student(101, "Aditya");



        // getClass()
        System.out.println(
                student.getClass()
        );



        /*
        Output:

        class Student

        */
    }
}