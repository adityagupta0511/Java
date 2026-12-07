// ---------------- Lambda Expression in Java ----------------

/*

Definition:
-----------
A Lambda Expression is a short way of
implementing a Functional Interface.

It was introduced in Java 8.

Lambda Expressions reduce boilerplate code
and make programs more readable.

----------------------------------------------------------
Why Lambda Expression?
----------------------------------------------------------

Before Java 8:

To implement a Functional Interface,
we had to create a separate Class.

This increased code length.

Lambda Expressions provide a shorter
and cleaner way.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

(parameters) -> {

    // Code
};

----------------------------------------------------------
Parts of Lambda Expression:
----------------------------------------------------------

1. Parameters

(parameter)

2. Arrow Operator

->

3. Body

{

}

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Less Code
2. Better Readability
3. Functional Programming
4. Easy Event Handling
5. Stream API Support

----------------------------------------------------------
Requirement:
----------------------------------------------------------

Lambda Expressions work only with
Functional Interfaces.

A Functional Interface contains
exactly one Abstract Method.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Functional Interface.
2. Create Abstract Method.
3. Create Lambda Expression.
4. Store in Interface Reference.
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
1. Stream API
2. Multithreading
3. Event Handling
4. Collections Framework
5. Functional Programming

*/

@FunctionalInterface
interface Message {

    // Abstract Method
    void show();
}

public class oop53 {

    public static void main(String[] args) {

        // Lambda Expression
        Message message = () -> {
            System.out.println("Hello Java");
        };

        // Call Method
        message.show();

        /*
        Output:

        Hello Java

        */
    }
}