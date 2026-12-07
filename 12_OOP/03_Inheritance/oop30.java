// ---------------- IS-A Relationship in Java ----------------

/*

Definition:
-----------
IS-A Relationship represents Inheritance.

If one Class inherits another Class,
then an IS-A Relationship exists between them.

----------------------------------------------------------
Meaning:
----------------------------------------------------------

Child Class IS-A Parent Class

Example:

Dog extends Animal

Dog IS-A Animal

----------------------------------------------------------
Why IS-A Relationship is Important?
----------------------------------------------------------

1. Identifies Inheritance
2. Supports Code Reusability
3. Helps in Polymorphism
4. Creates Parent-Child Relationship
5. Improves Program Design

----------------------------------------------------------
Examples:
----------------------------------------------------------

Student IS-A Person

Car IS-A Vehicle

Dog IS-A Animal

Manager IS-A Employee

SavingsAccount IS-A BankAccount

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class Child extends Parent {

}

Whenever extends keyword is used,
IS-A Relationship is created.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Child Class.
3. Use extends Keyword.
4. Create Child Object.
5. Access Parent Members.
6. Display Output.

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
}

class Dog extends Animal {

    // Child Method
    void bark() {
        System.out.println("Dog is Barking");
    }
}

public class oop30 {

    public static void main(String[] args) {

        // Create Child Object
        Dog dog = new Dog();

        // Parent Method
        dog.eat();

        // Child Method
        dog.bark();

        /*
        Output:

        Animal is Eating
        Dog is Barking

        */
    }
}