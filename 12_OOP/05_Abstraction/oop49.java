// ---------------- Static Method in Interface ----------------

/*

Definition:
-----------
A Static Method inside an Interface is a
Method that belongs to the Interface itself
instead of an Object.

It was introduced in Java 8.

The static keyword is used to create
a Static Method.

----------------------------------------------------------
Why Static Method was Introduced?
----------------------------------------------------------

Some utility methods are related to the
Interface but do not require an Object.

Such methods can be declared as Static.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

interface InterfaceName {

    static void methodName() {

        // Method Body
    }
}

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Introduced in Java 8.
2. Uses static keyword.
3. Contains Method Body.
4. Belongs to Interface.
5. Cannot be overridden.
6. Called using Interface Name.

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Utility Methods
2. Better Organization
3. No Object Creation Required
4. Code Reusability
5. Better API Design

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Interface.
2. Create Static Method.
3. Create Class.
4. Implement Interface.
5. Call Static Method using Interface Name.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Utility Methods
2. Collection Framework
3. Stream API
4. Framework Development
5. Enterprise Applications

*/

interface Animal {

    // Static Method
    static void display() {
        System.out.println("Animal Interface Method");
    }
}

class Dog implements Animal {

}

public class oop49 {

    public static void main(String[] args) {

        // Call Static Method
        Animal.display();

        /*
        Output:

        Animal Interface Method

        */
    }
}