// ---------------- Abstract Class in Java ----------------

/*

Definition:
-----------
An Abstract Class is a Class that is
declared using the abstract keyword.

An Abstract Class cannot be instantiated
(Object cannot be created directly).

It is mainly used to achieve Abstraction.

----------------------------------------------------------
What is Abstraction?
----------------------------------------------------------

Abstraction means hiding implementation
details and showing only essential features.

Example:

ATM Machine

You can withdraw money without knowing
the internal implementation.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

abstract class ClassName {

}

Example:

abstract class Animal {

}

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Declared using abstract keyword.
2. Object cannot be created directly.
3. Can contain Abstract Methods.
4. Can contain Normal Methods.
5. Can contain Constructors.
6. Can contain Variables.

----------------------------------------------------------
Abstract Method:
----------------------------------------------------------

A Method declared without a body.

Syntax:

abstract void sound();

----------------------------------------------------------
Concrete Method:
----------------------------------------------------------

A Normal Method with implementation.

Syntax:

void eat() {

    System.out.println("Eating");
}

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. If a Class contains an Abstract Method,
   the Class must be Abstract.

2. Child Class must implement all
   Abstract Methods.

3. Abstract Class can have both
   Abstract and Non-Abstract Methods.

----------------------------------------------------------
Why Abstract Class?
----------------------------------------------------------

1. Achieve Abstraction
2. Force Child Classes to provide
   specific implementations.
3. Code Reusability
4. Better Design

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Abstract Class.
2. Create Abstract Method.
3. Create Normal Method.
4. Create Child Class.
5. Implement Abstract Method.
6. Create Child Object.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Systems
2. Payment Gateways
3. Employee Management
4. Framework Development
5. Game Development

*/

abstract class Animal {

    // Abstract Method
    abstract void sound();

    // Concrete Method
    void eat() {
        System.out.println("Animal is Eating");
    }
}

class Dog extends Animal {

    // Implementation of Abstract Method
    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}

public class oop43 {

    public static void main(String[] args) {

        // Upcasting
        Animal animal = new Dog();

        // Call Methods
        animal.sound();
        animal.eat();

        /*
        Output:

        Dog Barks
        Animal is Eating

        */
    }
}