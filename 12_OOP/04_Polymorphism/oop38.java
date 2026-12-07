// ---------------- Runtime Polymorphism in Java ----------------

/*

Definition:
-----------
Runtime Polymorphism is the process in which
the Method to be executed is decided at Runtime
instead of Compile Time.

It is achieved using:

1. Method Overriding
2. Upcasting (Parent Reference)

----------------------------------------------------------
Why Runtime Polymorphism?
----------------------------------------------------------

It allows Java to decide which Method
should execute while the program is running.

This provides flexibility and dynamic behavior.

----------------------------------------------------------
Requirements:
----------------------------------------------------------

1. Inheritance
2. Method Overriding
3. Parent Reference Variable
4. Child Object

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Parent reference = new Child();

Example:

Animal animal = new Dog();

----------------------------------------------------------
How It Works?
----------------------------------------------------------

Reference Type:
---------------
Animal

Object Type:
------------
Dog

Method Called:
--------------
sound()

Method Executed:
----------------
Dog's sound()

Decision is taken at Runtime.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Child Class.
3. Override Method.
4. Create Parent Reference.
5. Store Child Object.
6. Call Method.
7. JVM decides Method at Runtime.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Payment Systems
2. Banking Applications
3. Employee Management
4. Game Development
5. Framework Design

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
}

public class oop38 {

    public static void main(String[] args) {

        // Parent Reference
        Animal animal = new Dog();

        // Runtime Polymorphism
        animal.sound();

        /*
        Output:

        Dog Barks

        */
    }
}