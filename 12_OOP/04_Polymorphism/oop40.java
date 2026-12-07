// ---------------- Downcasting in Java ----------------

/*

Definition:
-----------
Downcasting is the process of converting
a Parent Class Reference back into a
Child Class Reference.

Unlike Upcasting, Downcasting is
not automatic.

It must be done explicitly.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Child reference = (Child) parentReference;

Example:

Dog dog = (Dog) animal;

----------------------------------------------------------
Why Downcasting?
----------------------------------------------------------

After Upcasting, Child Specific Members
cannot be accessed.

Downcasting allows access to
Child Specific Methods and Variables.

----------------------------------------------------------
Flow:
----------------------------------------------------------

Dog dog = new Dog();

Animal animal = dog;      // Upcasting

Dog d = (Dog) animal;     // Downcasting

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. Explicit Casting Required.
2. Parent Reference must refer
   to Child Object.
3. Wrong Casting causes
   ClassCastException.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Child Class.
3. Perform Upcasting.
4. Perform Downcasting.
5. Access Child Members.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Runtime Polymorphism
2. Framework Development
3. Collection Framework
4. Banking Systems
5. Enterprise Applications

*/

class Animal {

    // Parent Method
    void sound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {

    // Child Method
    void run() {
        System.out.println("Dog Runs");
    }
}

public class oop40 {

    public static void main(String[] args) {

        // Upcasting
        Animal animal = new Dog();

        // Downcasting
        Dog dog = (Dog) animal;

        // Child Method
        dog.run();

        /*
        Output:

        Dog Runs

        */
    }
}