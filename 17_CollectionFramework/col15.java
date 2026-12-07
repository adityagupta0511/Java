// ---------------- ArrayDeque ----------------

/*

Definition:
-----------
ArrayDeque is a resizable array
implementation of Deque.

Features:
---------
1. Faster than Stack
2. Faster than LinkedList Queue
3. Dynamic Size
4. No Null Values Allowed

----------------------------------------------------------
Syntax:
----------------------------------------------------------

ArrayDeque<Type> obj =
        new ArrayDeque<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create ArrayDeque.
2. Add Elements.
3. Access First Element.
4. Remove First Element.
5. Display Result.

Time Complexity:
----------------
add()    -> O(1)
remove() -> O(1)
peek()   -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Queue Operations
2. Stack Operations
3. Task Scheduling

*/

import java.util.ArrayDeque; // Import ArrayDeque

public class col15 {

    public static void main(String[] args) {

        // Create ArrayDeque
        ArrayDeque<String> names =
                new ArrayDeque<>();

        // Add Elements
        names.add("Rahul");
        names.add("Aman");
        names.add("Vikas");

        // Display ArrayDeque
        System.out.println("ArrayDeque : "
                + names);

        // Display First Element
        System.out.println("First Element : "
                + names.peek());

        // Remove First Element
        names.remove();

        // Display Updated ArrayDeque
        System.out.println("Updated ArrayDeque : "
                + names);

        /*
        Output:

        ArrayDeque : [Rahul, Aman, Vikas]
        First Element : Rahul
        Updated ArrayDeque : [Aman, Vikas]

        */

    }
}