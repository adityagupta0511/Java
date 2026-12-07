// ---------------- Object Class in Java ----------------

/*

Definition:
-----------
Object Class is the root class of Java.

Every Class in Java directly or indirectly
inherits the Object Class.

It belongs to:

java.lang.Object

Package:
--------
java.lang

----------------------------------------------------------
Hierarchy:
----------------------------------------------------------

Object
   ↑
Student
   ↑
Employee
   ↑
Manager

All Classes inherit Object Class.

----------------------------------------------------------
Why Object Class is Important?
----------------------------------------------------------

Because it provides common methods that
can be used by every Java Object.

Examples:
---------
toString()
equals()
hashCode()
getClass()

----------------------------------------------------------
Important Methods:
----------------------------------------------------------

1. toString()
2. equals()
3. hashCode()
4. getClass()

----------------------------------------------------------
1. toString()
----------------------------------------------------------

Converts Object into String form.

Syntax:

object.toString();

----------------------------------------------------------
2. equals()
----------------------------------------------------------

Compares Object Contents.

Syntax:

object1.equals(object2);

----------------------------------------------------------
3. hashCode()
----------------------------------------------------------

Returns hash value of Object.

Syntax:

object.hashCode();

----------------------------------------------------------
4. getClass()
----------------------------------------------------------

Returns runtime Class information.

Syntax:

object.getClass();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Create an Object.
3. Call Object Class Methods.
4. Display Results.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Object Comparison
2. Debugging
3. Collection Framework
4. HashMap and HashSet
5. Runtime Information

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

    // Override toString()
    public String toString() {

        return "Name : " + name + ", Roll Number : " + rollNumber;
    }
}

public class oop15 {

    public static void main(String[] args) {

        // Create Objects
        Student student1 = new Student("Aditya", 101);
        Student student2 = new Student("Aditya", 101);

        // toString()
        System.out.println("toString()");
        System.out.println(student1);

        
        // equals()
        System.out.println("equals()");
        System.out.println(student1.equals(student2));


        // hashCode()
        System.out.println("hashCode()");
        System.out.println(student1.hashCode());


        // getClass()
        System.out.println("getClass()");
        System.out.println(student1.getClass());

        /*
        Output:

        toString()
        Name : Aditya, Roll Number : 101

        equals()
        false

        hashCode()
        366712642

        getClass()
        class Student

        */
    }
}