// ---------------- Upcasting in Java ----------------

/*

Definition:
-----------
Upcasting is the process of storing a
Child Class Object inside a Parent Class
Reference Variable.

It happens automatically in Java.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Parent reference = new Child();

Example:

Animal animal = new Dog();

----------------------------------------------------------
Why Upcasting?
----------------------------------------------------------

Upcasting is used to achieve:

1. Runtime Polymorphism
2. Dynamic Method Dispatch
3. Flexible Programming
4. Generic Code Design

----------------------------------------------------------
How It Works?
----------------------------------------------------------

Reference Type:
---------------
Parent Class

Object Type:
------------
Child Class

Example:

Animal animal = new Dog();

Reference Type = Animal

Object Type = Dog

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. Child Object can be stored in
   Parent Reference.

2. Parent Members can be accessed.

3. Child Specific Members cannot
   be accessed directly.

4. Overridden Methods execute
   according to Object Type.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Child Class.
3. Override Method.
4. Create Parent Reference.
5. Store Child Object.
6. Call Method.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Runtime Polymorphism
2. Framework Development
3. Payment Systems
4. Banking Applications
5. Collection Framework

*/

class Animal {

    // Parent Method
    void sound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {

    // Overridden Method
    void sound() {
        System.out.println("Dog Barks");
    }

    // Child Method
    void run() {
        System.out.println("Dog Runs");
    }
}

public class oop39 {

    public static void main(String[] args) {

        // Upcasting
        Animal animal = new Dog();

        // Runtime Polymorphism
        animal.sound();

        /*
        Output:

        Dog Barks

        */
    }
}