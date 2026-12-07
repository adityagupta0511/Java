// ---------------- @Override Annotation in Java ----------------

/*

Definition:
-----------
@Override is an Annotation used to indicate
that a Method is overriding a Method of
the Parent Class.

It helps the Compiler verify that
Method Overriding is done correctly.

----------------------------------------------------------
What is an Annotation?
----------------------------------------------------------

An Annotation provides extra information
to the Compiler.

Example:

@Override

@Deprecated

@SuppressWarnings

----------------------------------------------------------
Why @Override is Needed?
----------------------------------------------------------

Without @Override:

If a Method name is typed incorrectly,
the Compiler may not detect the mistake.

With @Override:

Compiler checks whether the Method
actually overrides a Parent Method.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

@Override
returnType methodName() {

}

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Detects Mistakes Early
2. Improves Readability
3. Improves Code Quality
4. Makes Overriding Clear
5. Helps Maintenance

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Create Child Class.
3. Override Method.
4. Add @Override Annotation.
5. Create Object.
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
1. Runtime Polymorphism
2. Framework Development
3. Enterprise Applications
4. Banking Systems
5. Software Development

*/

class Animal {

    // Parent Method
    void sound() {
        System.out.println("Animal Sound");
    }
}

class Dog extends Animal {

    // Overriding Method
    @Override
    void sound() {
        System.out.println("Dog Barks");
    }
}

public class oop41 {

    public static void main(String[] args) {

        // Create Object
        Dog dog = new Dog();

        // Call Method
        dog.sound();

        /*
        Output:

        Dog Barks

        */
    }
}