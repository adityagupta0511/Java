// ---------------- Default Method in Interface ----------------

/*

Definition:
-----------
A Default Method is a Method inside an
Interface that has a body.

It was introduced in Java 8.

The default keyword is used to create
a Default Method.

----------------------------------------------------------
Why Default Method was Introduced?
----------------------------------------------------------

Before Java 8:

If a new Method was added to an Interface,
all implementing Classes had to implement it.

This caused compatibility problems.

Default Methods solved this problem by
providing a Method Body inside the Interface.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

interface InterfaceName {

    default void methodName() {

        // Method Body
    }
}

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Introduced in Java 8.
2. Uses default keyword.
3. Contains Method Body.
4. Can be inherited by Classes.
5. Can be overridden.

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Backward Compatibility
2. Code Reusability
3. Less Code Duplication
4. Interface Evolution
5. Better Design

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Interface.
2. Create Default Method.
3. Create Abstract Method.
4. Implement Interface.
5. Override Abstract Method.
6. Call Methods.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Collection Framework
2. Stream API
3. Enterprise Applications
4. Framework Development
5. API Design

*/

interface Animal {

    // Abstract Method
    void sound();

    // Default Method
    default void eat() {
        System.out.println("Animal is Eating");
    }
}

class Dog implements Animal {

    // Implementation
    @Override
    public void sound() {
        System.out.println("Dog Barks");
    }
}

public class oop48 {

    public static void main(String[] args) {

        // Create Object
        Dog dog = new Dog();

        dog.sound();
        dog.eat();

        /*
        Output:

        Dog Barks
        Animal is Eating

        */
    }
}