// ---------------- Private Method in Interface ----------------

/*

Definition:
-----------
A Private Method inside an Interface is a
Method that can only be used within the
same Interface.

It was introduced in Java 9.

The private keyword is used to create
a Private Method.

----------------------------------------------------------
Why Private Method was Introduced?
----------------------------------------------------------

Sometimes multiple Default Methods
contain common code.

Instead of duplicating code, we can
move that code into a Private Method.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

interface InterfaceName {

    private void methodName() {

        // Method Body
    }
}

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Introduced in Java 9.
2. Uses private keyword.
3. Contains Method Body.
4. Accessible only inside Interface.
5. Cannot be inherited.
6. Cannot be overridden.

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Code Reusability
2. Avoids Code Duplication
3. Better Encapsulation
4. Cleaner Interface Design
5. Easy Maintenance

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Interface.
2. Create Private Method.
3. Create Default Method.
4. Call Private Method.
5. Implement Interface.
6. Call Default Method.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Utility Logic
2. Framework Development
3. API Design
4. Enterprise Applications
5. Code Reusability

*/

interface Animal {

    // Private Method
    private void message() {
        System.out.println("Private Method Called");
    }

    // Default Method
    default void display() {

        message();
        System.out.println("Default Method");
    }
}

class Dog implements Animal {

}

public class oop50 {

    public static void main(String[] args) {

        // Create Object
        Dog dog = new Dog();

        // Call Default Method
        dog.display();

        /*
        Output:

        Private Method Called
        Default Method

        */
    }
}