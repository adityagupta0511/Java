// ---------------- StringBuffer in Java ----------------

/*

Definition:
-----------
StringBuffer is a mutable sequence of characters.

Mutable means:
--------------
The content can be modified without
creating a new object.

Unlike String:

1. String is Immutable
2. StringBuffer is Mutable

Features:
---------
1. Mutable
2. Thread Safe (Synchronized)
3. Dynamic in Size
4. More Efficient for Repeated Modifications

Common Methods:
---------------
1. append()
2. insert()
3. delete()
4. replace()
5. reverse()

Syntax:
-------
StringBuffer sb = new StringBuffer();

OR

StringBuffer sb =
        new StringBuffer("Java");

Example:
--------

Original:
Java

After append():
Java Programming

After insert():
Java Core Programming

After delete():
Java Programming

After replace():
Java Advanced Programming

After reverse():
gnimmargorP decnavdA avaJ

Algorithm:
----------
1. Create StringBuffer.
2. Append Text.
3. Insert Text.
4. Delete Characters.
5. Replace Characters.
6. Reverse StringBuffer.
7. Display Results.

Time Complexity:
----------------
append()   -> O(1)
insert()   -> O(n)
delete()   -> O(n)
replace()  -> O(n)
reverse()  -> O(n)

Space Complexity:
----------------
O(n)

Applications:
-------------
1. String Manipulation
2. Text Editors
3. Dynamic Text Generation
4. Multi-threaded Applications
5. Interview Problems

*/

public class str11 {

    public static void main(String[] args) {

        // Create StringBuffer
        StringBuffer sb = new StringBuffer("Java");


        //----------------- append() ------------------------

        // Add Text at End
        sb.append(" Programming");

        // Display Result
        System.out.println("After append():");
        System.out.println(sb);


        //----------------- insert() ---------------------
    
        // Insert Text at Index
        sb.insert(5, "Core ");

        // Display Result
        System.out.println("\nAfter insert():");
        System.out.println(sb);


        //-------------------- delete() ----------------------

        // Remove Characters
        sb.delete(5, 10);

        // Display Result
        System.out.println("\nAfter delete():");
        System.out.println(sb);


        //------------------ replace() ---------------------------

        // Replace Characters
        sb.replace(5, 16, "Advanced");

        // Display Result
        System.out.println("\nAfter replace():");
        System.out.println(sb);


        //-------------------- reverse() ---------------------

        // Reverse StringBuffer
        sb.reverse();

        // Display Result
        System.out.println("\nAfter reverse():");
        System.out.println(sb);



        /*
        Output:

        After append():
        Java Programming

        After insert():
        Java Core Programming

        After delete():
        Java Programming

        After replace():
        Java Advanced

        After reverse():
        decnavdA avaJ

        */

    }
}