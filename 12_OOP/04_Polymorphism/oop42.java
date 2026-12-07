// ---------------- Covariant Return Type in Java ----------------

/*

Definition:
-----------
Covariant Return Type allows an overridden
Method in the Child Class to return a
subclass type instead of the Parent type.

Introduced in:
--------------
Java 5

----------------------------------------------------------
Why Covariant Return Type?
----------------------------------------------------------

Normally, while overriding a Method,
the return type must remain the same.

However, Java allows the Child Method
to return a Child Class type.

This is called Covariant Return Type.

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. Inheritance must exist.
2. Method must be overridden.
3. Return type of Child Method must be
   a subclass of Parent Method return type.

----------------------------------------------------------
Example:
----------------------------------------------------------

Parent Method:

Animal getAnimal()

Child Method:

Dog getAnimal()

Dog is a subclass of Animal.

Therefore it is valid.

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Improves Readability
2. Reduces Type Casting
3. Better Object Handling
4. Supports Runtime Polymorphism

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Child Class.
3. Create Parent Method.
4. Override Method.
5. Return Child Object.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Factory Design Pattern
2. Framework Development
3. Enterprise Applications
4. Runtime Polymorphism
5. Object Creation APIs

*/

class Animal {

    // Parent Method
    Animal getObject() {

        System.out.println("Animal Object");
        return new Animal();
    }
}

class Dog extends Animal {

    // Covariant Return Type
    @Override
    Dog getObject() {

        System.out.println("Dog Object");
        return new Dog();
    }
}

public class oop42 {

    public static void main(String[] args) {

        // Upcasting
        Animal animal = new Dog();

        // Method Call
        animal.getObject();

        /*
        Output:

        Dog Object

        */
    }
}