// ---------------- Method Overriding ----------------

/*

Definition:
-----------
Method Overriding occurs when a child class
provides its own implementation of a method
that already exists in the parent class.

The child class method replaces the behavior
of the parent class method.

Method Overriding is an example of:

Runtime Polymorphism

Syntax:
--------

class Parent {

    void show() {

    }
}

class Child extends Parent {

    @Override
    void show() {

    }
}

Requirements:
-------------

1. Inheritance must exist.
2. Method name must be the same.
3. Parameters must be the same.
4. Return type must be the same
   (or compatible).
5. Access modifier should not be
   more restrictive.
6. Static methods cannot be overridden.

Example:
--------

class Animal {

    void sound() {

        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {

        System.out.println("Dog Barks");
    }
}

Visual Representation:
----------------------

Animal
   |
   |
   └── Dog
          |
          |
          └── sound()
                   |
                   |
                   └── Dog Version Executes

Working:
--------

Animal obj = new Dog();

obj.sound();

Execution:
----------
1. Reference Type  -> Animal
2. Object Type     -> Dog
3. Method Called   -> sound()
4. Dog's version executes

This is called Runtime Polymorphism because
the decision is made at runtime.

Advantages:
-----------

1. Runtime Polymorphism
2. Code Reusability
3. Flexibility
4. Extensibility
5. Supports Real-World Modeling

Difference Between Overloading and Overriding:
----------------------------------------------

Method Overloading:
-------------------
1. Same Class
2. Same Method Name
3. Different Parameters
4. Compile-Time Polymorphism

Method Overriding:
------------------
1. Parent and Child Class
2. Same Method Name
3. Same Parameters
4. Runtime Polymorphism

Algorithm:
----------

1. Create a Parent Class.
2. Create a Child Class using inheritance.
3. Define the same method in both classes.
4. Use @Override annotation.
5. Create an object of Child Class.
6. Call the method.
7. Child Class method executes.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------

1. Banking Systems
2. Employee Management Systems
3. Vehicle Management Systems
4. Game Development
5. Real-World Object-Oriented Applications

*/

// Parent Class
class Animal {

    // Parent Method
    void sound() {
        System.out.println("Animal Makes Sound");
    }
}

// Child Class
class Dog extends Animal {

    // Overridden Method
    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}

public class func11 {
    public static void main(String[] args) {

        // Create Child Object
        Dog obj = new Dog();

        // Call Overridden Method
        obj.sound();

        /*
        Output:
        Dog Barks
        */
    }
}