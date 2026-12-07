// ---------------- Inner Class in Java ----------------

/*

Definition:
-----------
An Inner Class is a Class that is declared
inside another Class.

The Outer Class contains the Inner Class.

----------------------------------------------------------
Why Inner Class?
----------------------------------------------------------

Sometimes a Class is useful only for
one specific Class.

Instead of creating a separate Class,
we can create it inside another Class.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class Outer {

    class Inner {

    }
}

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Declared inside another Class.
2. Can access all members of Outer Class.
3. Improves Encapsulation.
4. Improves Code Organization.
5. Creates Logical Grouping.

----------------------------------------------------------
Types of Inner Classes:
----------------------------------------------------------

1. Member Inner Class
2. Static Nested Class
3. Local Inner Class
4. Anonymous Inner Class

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Outer Class.
2. Create Inner Class.
3. Create Outer Object.
4. Create Inner Object.
5. Call Method.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. GUI Programming
2. Event Handling
3. Framework Development
4. Banking Applications
5. Enterprise Applications

*/

class Outer {

    // Outer Variable
    int number = 100;

    // Inner Class
    class Inner {

        void display() {

            System.out.println("Outer Variable : " + number);
        }
    }
}

public class oop66 {

    public static void main(String[] args) {

        // Outer Object
        Outer outer = new Outer();

        // Inner Object
        Outer.Inner inner = outer.new Inner();

        // Method Call
        inner.display();

        /*
        Output:

        Outer Variable : 100

        */
    }
}