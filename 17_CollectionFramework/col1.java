// ---------------- Introduction to Collection Framework ----------------

/*

Definition:
-----------
Collection Framework in Java is a set of
classes and interfaces used to store and
manage data dynamically.

It provides ready-made data structures like:

1. ArrayList
2. LinkedList
3. HashSet
4. HashMap
5. Queue

Why Use Collection Framework?
-----------------------------
1. Dynamic Size
2. Easy Data Manipulation
3. Faster Searching and Sorting
4. Reusable Data Structures
5. Better Performance

Important Interfaces:
---------------------
1. Collection
2. List
3. Set
4. Queue
5. Map

Hierarchy:
----------
Iterable
   |
Collection
   |
---------------------------------
|              |               |
List          Set            Queue

Map is separate from Collection.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Collection<Type> obj = new ArrayList<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import Collection Classes.
2. Create a Collection Object.
3. Add Elements.
4. Access Elements.
5. Perform Operations.
6. Display Data.

Time Complexity:
----------------
O(1)  -> Basic Operations

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Student Management System
2. Banking System
3. Employee Management System
4. Hospital Management System
5. E-Commerce Applications

*/

import java.util.ArrayList;   // Import ArrayList class
import java.util.Collection;  // Import Collection interface

public class col1 {

    public static void main(String[] args) {

        // Create Collection Object
        Collection<String> courses = new ArrayList<>();

        // Add Elements
        courses.add("Java");
        courses.add("Python");
        courses.add("C++");

        // Display Collection
        System.out.println("Courses : " + courses);

        // Display Size
        System.out.println("Size : " + courses.size());

        // Check Element
        System.out.println("Contains Java : "
                + courses.contains("Java"));

        /*
        Output:

        Courses : [Java, Python, C++]
        Size : 3
        Contains Java : true

        */
    }
}