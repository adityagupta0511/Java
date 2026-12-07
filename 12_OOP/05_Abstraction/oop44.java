// ---------------- Abstract Method in Java ----------------

/*

Definition:
-----------
An Abstract Method is a Method that is
declared without a body (implementation).

It contains only the Method Declaration.

The implementation is provided by
the Child Class.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

abstract returnType methodName();

Example:

abstract void sound();

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Declared using abstract keyword.
2. Does not have a Method Body.
3. Must be inside an Abstract Class
   or Interface.
4. Child Class must implement it.
5. Used to achieve Abstraction.

----------------------------------------------------------
Why Abstract Method?
----------------------------------------------------------

Sometimes the Parent Class knows
what operation should be performed
but does not know how it should
be implemented.

In such cases, Abstract Methods
are used.

----------------------------------------------------------
Real Life Example:
----------------------------------------------------------

Animal

sound()

Different Animals produce
different sounds.

Dog  -> Bark

Cat  -> Meow

Cow  -> Moo

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. Abstract Method has no body.

Valid:

abstract void display();

--------------------------------

2. If a Class contains an Abstract Method,
   the Class must be Abstract.

--------------------------------

3. Child Class must implement all
   Abstract Methods.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Abstract Class.
2. Create Abstract Method.
3. Create Child Class.
4. Override Abstract Method.
5. Create Object.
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
1. Banking Systems
2. Payment Systems
3. Employee Management
4. Framework Design
5. Game Development

*/

abstract class Animal {

    // Abstract Method
    abstract void sound();
}

class Dog extends Animal {

    // Method Implementation
    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}

public class oop44 {

    public static void main(String[] args) {

        // Upcasting
        Animal animal = new Dog();

        // Call Method
        animal.sound();

        /*
        Output:

        Dog Barks

        */
    }
}