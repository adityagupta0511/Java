// ---------------- Functional Interface in Java ----------------

/*

Definition:
-----------
A Functional Interface is an Interface
that contains exactly ONE Abstract Method.

It is mainly used with:

1. Lambda Expressions
2. Method References
3. Functional Programming

----------------------------------------------------------
Introduced:
----------------------------------------------------------

Java 8

----------------------------------------------------------
Examples from Java API:
----------------------------------------------------------

Runnable

Callable

Comparator

Predicate

Consumer

Supplier

Function

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. Only One Abstract Method.

2. Multiple Default Methods Allowed.

3. Multiple Static Methods Allowed.

4. @FunctionalInterface Annotation
   is Optional but Recommended.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

@FunctionalInterface
interface InterfaceName {

    void show();
}

----------------------------------------------------------
Why Functional Interface?
----------------------------------------------------------

1. Supports Lambda Expressions
2. Less Boilerplate Code
3. Functional Programming
4. Better Readability
5. Modern Java Development

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Functional Interface.
2. Create One Abstract Method.
3. Implement Interface.
4. Override Method.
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
1. Stream API
2. Multithreading
3. Event Handling
4. Functional Programming
5. Enterprise Applications

*/

@FunctionalInterface
interface Message {

    // Single Abstract Method
    void show();
}

class Demo implements Message {

    // Method Implementation
    @Override
    public void show() {
        System.out.println("Hello Java");
    }
}

public class oop52 {

    public static void main(String[] args) {

        // Create Object
        Message message = new Demo();

        // Call Method
        message.show();

        /*
        Output:

        Hello Java

        */
    }
}