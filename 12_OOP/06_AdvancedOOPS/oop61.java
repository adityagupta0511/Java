// ---------------- Cloneable Interface in Java ----------------

/*

Definition:
-----------
Cloneable is a Marker Interface provided
by Java.

It indicates that an Object can be cloned
(copied).

Package:
--------
java.lang

----------------------------------------------------------
What is Cloning?
----------------------------------------------------------

Cloning means creating an exact copy
of an existing Object.

Original Object
       ↓
Copy Object

----------------------------------------------------------
Why Cloneable Interface?
----------------------------------------------------------

Object Class provides clone() Method.

But clone() can be used only if the Class
implements Cloneable Interface.

Otherwise JVM throws Exception.

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Marker Interface
2. No Methods
3. No Variables
4. Used with clone() Method
5. Supports Object Copying

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class Student
implements Cloneable {

}
 
----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Class.
2. Implement Cloneable.
3. Override clone() Method.
4. Create Object.
5. Clone Object.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Object Copying
2. Game Development
3. Framework Development
4. Enterprise Applications
5. Data Duplication

*/

class Student implements Cloneable {

    int id;
    String name;

    // Constructor
    Student(int id, String name) {

        this.id = id;
        this.name = name;
    }

    // Override clone()
    @Override
    protected Object clone()
            throws CloneNotSupportedException {

        return super.clone();
    }
}

public class oop61 {

    public static void main(String[] args)
            throws CloneNotSupportedException {

        // Original Object
        Student s1 =
                new Student(101, "Aditya");

        // Clone Object
        Student s2 =
                (Student) s1.clone();



        System.out.println(
                "ID : " + s2.id
        );

        System.out.println(
                "Name : " + s2.name
        );



        /*
        Output:

        ID : 101
        Name : Aditya

        */
    }
}