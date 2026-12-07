// ---------------- Extending Interface in Java ----------------

/*

Definition:
-----------
An Interface can inherit another Interface.

This is called Extending Interface.

The extends keyword is used to inherit
one Interface into another Interface.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

interface A {

}

interface B extends A {

}

----------------------------------------------------------
Why Extending Interface?
----------------------------------------------------------

1. Code Reusability
2. Better Organization
3. Multiple Inheritance Support
4. Interface Hierarchy
5. Better Design

----------------------------------------------------------
Important Point:
----------------------------------------------------------

Class uses:

implements

Interface uses:

extends

----------------------------------------------------------
Example:
----------------------------------------------------------

interface Animal {

    void eat();
}

interface Dog extends Animal {

    void bark();
}

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. Interface can extend another Interface.

2. Interface can extend multiple Interfaces.

3. Class implements Interface.

4. Child Interface inherits all Methods
   of Parent Interface.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Interface.
2. Create Child Interface.
3. Use extends Keyword.
4. Create Class.
5. Implement Child Interface.
6. Override All Methods.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Framework Development
2. Banking Systems
3. Enterprise Applications
4. API Design
5. Spring Framework

*/

interface Animal {

    // Parent Interface Method
    void eat();
}

interface Dog extends Animal {

    // Child Interface Method
    void bark();
}

class Puppy implements Dog {

    // Implementation
    @Override
    public void eat() {
        System.out.println("Puppy is Eating");
    }

    // Implementation
    @Override
    public void bark() {
        System.out.println("Puppy is Barking");
    }
}

public class oop47 {

    public static void main(String[] args) {

        // Create Object
        Puppy puppy = new Puppy();

        puppy.eat();
        puppy.bark();

        /*
        Output:

        Puppy is Eating
        Puppy is Barking

        */
    }
}