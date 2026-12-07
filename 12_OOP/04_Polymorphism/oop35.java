// ---------------- Polymorphism in Java ----------------

/*

Definition:
-----------
Polymorphism means "Many Forms".

The same Method or Object can behave
differently in different situations.

Poly = Many

Morphism = Forms

----------------------------------------------------------
Real Life Example:
----------------------------------------------------------

Person

Person can behave as:

1. Student
2. Teacher
3. Employee

Same Person
Different Forms

----------------------------------------------------------
Why Polymorphism is Needed?
----------------------------------------------------------

1. Code Reusability
2. Flexibility
3. Easy Maintenance
4. Better Program Design
5. Runtime Decision Making

----------------------------------------------------------
Types of Polymorphism:
----------------------------------------------------------

1. Compile Time Polymorphism
   (Method Overloading)

2. Runtime Polymorphism
   (Method Overriding)

----------------------------------------------------------
1. Compile Time Polymorphism
----------------------------------------------------------

Method Call is decided during Compilation.

Achieved Using:

Method Overloading

Example:

add(int a, int b)

add(int a, int b, int c)

----------------------------------------------------------
2. Runtime Polymorphism
----------------------------------------------------------

Method Call is decided during Runtime.

Achieved Using:

Method Overriding

Example:

Animal animal = new Dog();

animal.sound();

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Parent reference = Child Object;

Example:

Animal animal = new Dog();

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
1. Banking Systems
2. Payment Gateways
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

public class oop35 {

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