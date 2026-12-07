// ---------------- Interface Reference Variable in Java ----------------

/*

Definition:
-----------
An Interface Reference Variable is a
reference variable of an Interface type
that stores the Object of a Class
implementing that Interface.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

InterfaceName reference =
        new ImplementingClass();

Example:

Animal animal = new Dog();

----------------------------------------------------------
Why Interface Reference Variable?
----------------------------------------------------------

1. Achieve Runtime Polymorphism
2. Loose Coupling
3. Flexibility
4. Better Design
5. Interface-Based Programming

----------------------------------------------------------
How It Works?
----------------------------------------------------------

Reference Type:
---------------
Interface

Object Type:
------------
Implementing Class

Example:

Animal animal = new Dog();

Reference Type = Animal

Object Type = Dog

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. Interface Object cannot be created.

2. Interface Reference can store
   Implementing Class Object.

3. Only Interface Members can be
   accessed through Interface Reference.

4. Overridden Methods execute according
   to Object Type.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Interface.
2. Create Method Declaration.
3. Create Implementing Class.
4. Override Method.
5. Create Interface Reference.
6. Store Class Object.
7. Call Method.
8. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. JDBC
2. Collection Framework
3. Spring Framework
4. Payment Systems
5. Enterprise Applications

*/

interface Animal {

    // Abstract Method
    void sound();
}

class Dog implements Animal {

    // Method Implementation
    @Override
    public void sound() {
        System.out.println("Dog Barks");
    }

    // Child Specific Method
    void run() {
        System.out.println("Dog Runs");
    }
}

public class oop51 {

    public static void main(String[] args) {

        // Interface Reference Variable
        Animal animal = new Dog();

        // Method Call
        animal.sound();

        /*
        Output:

        Dog Barks

        */
    }
}