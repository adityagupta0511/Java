// ---------------- Hierarchical Inheritance in Java ----------------

/*

Definition:
-----------
Hierarchical Inheritance is a type of
Inheritance in which multiple Child Classes
inherit from a single Parent Class.

----------------------------------------------------------
Structure:
----------------------------------------------------------

          Parent
         /      \
        /        \
    Child1     Child2
        \
         \
       Child3

OR

          Animal
        /    |    \
       /     |     \
     Dog    Cat   Cow

----------------------------------------------------------
Real Life Example:
----------------------------------------------------------

Animal
  ↑
Dog

Animal
  ↑
Cat

Animal
  ↑
Cow

Animal Properties:
------------------
eat()

Dog Properties:
---------------
bark()

Cat Properties:
---------------
meow()

Cow Properties:
---------------
sound()

----------------------------------------------------------
Why Hierarchical Inheritance is Needed?
----------------------------------------------------------

1. Code Reusability
2. Common Features Shared
3. Easy Maintenance
4. Reduces Duplicate Code
5. Better Program Structure

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class Parent {

}

class Child1 extends Parent {

}

class Child2 extends Parent {

}

class Child3 extends Parent {

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Multiple Child Classes.
3. Inherit Parent Class using extends.
4. Create Child Objects.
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
2. School Management
3. Employee Management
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

class Cat extends Animal {

    // Child Method
    void meow() {
        System.out.println("Cat is Meowing");
    }
}

class Cow extends Animal {

    // Child Method
    void sound() {
        System.out.println("Cow is Mooing");
    }
}

public class oop26 {

    public static void main(String[] args) {

        // Dog Object
        Dog dog = new Dog();
        dog.eat();
        dog.bark();


        // Cat Object
        Cat cat = new Cat();
        cat.eat();
        cat.meow();

        // Cow Object
        Cow cow = new Cow();
        cow.eat();
        cow.sound();

        /*
        Output:

        Animal is Eating
        Dog is Barking

        Animal is Eating
        Cat is Meowing

        Animal is Eating
        Cow is Mooing

        */
    }
}