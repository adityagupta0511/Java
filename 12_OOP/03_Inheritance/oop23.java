// ---------------- Inheritance in Java ----------------

/*

Definition:
-----------
Inheritance is the process of acquiring
the properties and behaviors of one Class
into another Class.

The Class whose members are inherited
is called Parent Class (Super Class).

The Class that inherits the members
is called Child Class (Sub Class).

----------------------------------------------------------
Real Life Example:
----------------------------------------------------------

Animal
   ↑
Dog

Animal Properties:
------------------
eat()
sleep()

Dog Properties:
---------------
bark()

Dog can use:
------------
eat()
sleep()
bark()

----------------------------------------------------------
Why Inheritance is Needed?
----------------------------------------------------------

1. Code Reusability
2. Reduces Code Duplication
3. Easy Maintenance
4. Improves Readability
5. Supports Method Overriding

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class Parent {

}

class Child extends Parent {

}

----------------------------------------------------------
Keywords Used:
----------------------------------------------------------

extends

Example:

class Dog extends Animal {

}

----------------------------------------------------------
Terminology:
----------------------------------------------------------

Parent Class
-------------
Also Called:

1. Super Class
2. Base Class

Child Class
------------
Also Called:

1. Sub Class
2. Derived Class

----------------------------------------------------------
Features Inherited:
----------------------------------------------------------

Child Class can inherit:

1. Variables
2. Methods

Child Class cannot inherit:

1. Constructors
2. Private Members

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Child Class.
3. Use extends Keyword.
4. Create Child Object.
5. Access Parent Methods.
6. Access Child Methods.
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
2. Employee Management
3. School Management
4. Hospital Management
5. Game Development

*/

class Animal {

    // Parent Method
    void eat() {
        System.out.println("Animal is Eating");
    }

    // Parent Method
    void sleep() {
        System.out.println("Animal is Sleeping");
    }
}

class Dog extends Animal {

    // Child Method
    void bark() {
        System.out.println("Dog is Barking");
    }
}

public class oop23 {

    public static void main(String[] args) {

        // Create Child Object
        Dog dog = new Dog();

        // Parent Methods
        dog.eat();
        dog.sleep();

        // Child Method
        dog.bark();

        /*
        Output:

        Animal is Eating
        Animal is Sleeping
        Dog is Barking

        */
    }
}