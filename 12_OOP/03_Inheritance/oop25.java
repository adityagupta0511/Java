// ---------------- Multilevel Inheritance in Java ----------------

/*

Definition:
-----------
Multilevel Inheritance is a type of
Inheritance in which a Class inherits
from another Class, and then another
Class inherits from it.

----------------------------------------------------------
Structure:
----------------------------------------------------------

Grand Parent
      ↑
Parent
      ↑
Child

----------------------------------------------------------
Real Life Example:
----------------------------------------------------------

Animal
   ↑
Dog
   ↑
Puppy

Animal Properties:
------------------
eat()

Dog Properties:
---------------
bark()

Puppy Properties:
-----------------
weep()

Puppy can access:

1. eat()
2. bark()
3. weep()

----------------------------------------------------------
Why Multilevel Inheritance is Needed?
----------------------------------------------------------

1. Code Reusability
2. Better Code Organization
3. Easy Maintenance
4. Reduces Code Duplication
5. Supports Hierarchical Design

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class A {

}

class B extends A {

}

class C extends B {

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Grand Parent Class.
2. Create Parent Class.
3. Create Child Class.
4. Use extends Keyword.
5. Create Child Object.
6. Access All Inherited Methods.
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

    // Grand Parent Method
    void eat() {
        System.out.println("Animal is Eating");
    }
}

class Dog extends Animal {

    // Parent Method
    void bark() {
        System.out.println("Dog is Barking");
    }
}

class Puppy extends Dog {

    // Child Method
    void weep() {
        System.out.println("Puppy is Weeping");
    }
}

public class oop25 {

    public static void main(String[] args) {

        // Create Child Object
        Puppy puppy = new Puppy();

        // Grand Parent Method
        puppy.eat();

        // Parent Method
        puppy.bark();

        // Child Method
        puppy.weep();

        /*
        Output:

        Animal is Eating
        Dog is Barking
        Puppy is Weeping

        */
    }
}