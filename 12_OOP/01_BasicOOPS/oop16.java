// ---------------- Garbage Collection in Java ----------------

/*

Definition:
-----------
Garbage Collection (GC) is the process of
automatically removing unused Objects from memory.

Java provides Automatic Memory Management.

The Garbage Collector destroys Objects that
are no longer referenced by any variable.

----------------------------------------------------------
Why Garbage Collection is Needed?
----------------------------------------------------------

Without Garbage Collection:

1. Memory Wastage
2. Memory Leak Problems
3. Program Performance Decreases

With Garbage Collection:

1. Unused Memory is Freed
2. Better Memory Management
3. Improved Performance

----------------------------------------------------------
Eligible for Garbage Collection:
----------------------------------------------------------

An Object becomes eligible for Garbage Collection
when it has no reference pointing to it.

Example:

Student student = new Student();

student = null;

Now the Object is eligible for GC.

----------------------------------------------------------
Ways to Make Objects Eligible for GC:
----------------------------------------------------------

1. Assign Reference to null
2. Reassign Reference Variable
3. Anonymous Object
4. Destroy Reference Chain

----------------------------------------------------------
1. Assign Reference to null
----------------------------------------------------------

Student student = new Student();

student = null;

----------------------------------------------------------
2. Reassign Reference Variable
----------------------------------------------------------

Student student1 = new Student();

student1 = new Student();

Old Object becomes eligible for GC.

----------------------------------------------------------
3. Anonymous Object
----------------------------------------------------------

new Student();

No Reference Variable is stored.

Object becomes eligible for GC.

----------------------------------------------------------
4. Destroy Reference Chain
----------------------------------------------------------

student1 = null;

student2 = null;

----------------------------------------------------------
gc() Method
----------------------------------------------------------

System.gc();

Used to request JVM to run Garbage Collector.

Note:
-----
JVM may or may not execute GC immediately.

----------------------------------------------------------
finalize() Method
----------------------------------------------------------

finalize() is called before an Object is
removed by Garbage Collector.

Note:
-----
finalize() is deprecated in modern Java
and should not be used in real projects.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Object.
2. Remove Reference.
3. Request Garbage Collection.
4. JVM identifies Unused Objects.
5. Memory is Released.

Time Complexity:
----------------
Depends on JVM Implementation

Space Complexity:
-----------------
Improves Available Memory

Applications:
-------------
1. Automatic Memory Management
2. Large Applications
3. Web Applications
4. Enterprise Systems
5. Android Applications

*/

class Student {

    // Constructor
    Student() {
        System.out.println("Object Created");
    }

    // finalize Method
    protected void finalize() {
        System.out.println("Object Destroyed");
    }
}

public class oop16 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student();

        // Object Eligible for GC
        student = null;

        // Request Garbage Collection
        System.gc();

        System.out.println("End of Program");

        /*
        Possible Output:

        Object Created
        Object Destroyed
        End of Program

        OR

        Object Created
        End of Program

        (GC Execution is not Guaranteed)

        */
    }
}