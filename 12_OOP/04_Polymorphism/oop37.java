// ---------------- Method Overriding in Java ----------------

/*

Definition:
-----------
Method Overriding occurs when a Child Class
provides its own implementation of a Method
that already exists in the Parent Class.

The Child Class Method replaces the
Parent Class Method.

It is an example of:

Runtime Polymorphism

----------------------------------------------------------
Why Method Overriding?
----------------------------------------------------------

To provide a specific implementation
of a Parent Class Method.

----------------------------------------------------------
Rules of Method Overriding:
----------------------------------------------------------

1. Method Name must be Same.
2. Parameters must be Same.
3. Return Type must be Same
   (or Covariant Return Type).
4. Inheritance is Required.
5. Access Modifier cannot be more restrictive.

----------------------------------------------------------
Example:
----------------------------------------------------------

Parent:

void sound() {

    System.out.println("Animal Sound");
}

Child:

void sound() {

    System.out.println("Dog Barks");
}

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Runtime Polymorphism
2. Code Reusability
3. Flexibility
4. Dynamic Method Dispatch
5. Better Program Design

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Child Class.
3. Inherit Parent Class.
4. Override Method.
5. Create Child Object.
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

public class oop37 {

    public static void main(String[] args) {

        // Create Child Object
        Dog dog = new Dog();

        // Call Overridden Method
        dog.sound();

        /*
        Output:

        Dog Barks

        */
    }
}