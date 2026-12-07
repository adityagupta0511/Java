// ---------------- Interface in Java ----------------

/*

Definition:
-----------
An Interface is a blueprint of a Class.

It is used to achieve:

1. 100% Abstraction
2. Multiple Inheritance
3. Loose Coupling

An Interface contains Method Declarations
and Constants.

----------------------------------------------------------
Why Interface?
----------------------------------------------------------

Suppose different Classes need the same
functionality but different implementations.

Interface defines WHAT to do.

Classes define HOW to do it.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

interface Animal {

    void sound();
}

class Dog implements Animal {

    public void sound() {

        System.out.println("Dog Barks");
    }
}

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Declared using interface keyword.
2. Cannot create Object directly.
3. Methods are public and abstract by default.
4. Variables are public static final by default.
5. Supports Multiple Inheritance.

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. Interface Methods are abstract by default.

2. Interface Variables are:
   public static final

3. Class uses implements keyword.

4. Child Class must implement all Methods.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Interface.
2. Declare Method.
3. Create Class.
4. Implement Interface.
5. Override Method.
6. Create Object.
7. Display Output.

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
3. Framework Development
4. JDBC
5. Spring Framework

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
}

public class oop45 {

    public static void main(String[] args) {

        // Interface Reference
        Animal animal = new Dog();

        // Method Call
        animal.sound();

        /*
        Output:

        Dog Barks

        */
    }
}