// ---------------- Deque Interface ----------------

/*

Definition:
-----------
Deque stands for:

Double Ended Queue

It allows insertion and deletion
from both ends.

Features:
---------
1. Insert at Front
2. Insert at Rear
3. Delete from Front
4. Delete from Rear

Important Methods:
------------------
1. addFirst()
2. addLast()
3. removeFirst()
4. removeLast()
5. peekFirst()
6. peekLast()

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Deque<Type> deque =
        new ArrayDeque<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Deque.
2. Add Elements at Both Ends.
3. Display Deque.
4. Remove Elements.
5. Display Result.

Time Complexity:
----------------
addFirst()    -> O(1)
addLast()     -> O(1)
removeFirst() -> O(1)
removeLast()  -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Browser History
2. Undo/Redo Operations
3. Sliding Window Problems

*/

import java.util.ArrayDeque; // Import ArrayDeque
import java.util.Deque;      // Import Deque

public class col14 {

    public static void main(String[] args) {

        // Create Deque
        Deque<Integer> deque =
                new ArrayDeque<>();

        // Insert at Front
        deque.addFirst(20);

        // Insert at Rear
        deque.addLast(30);

        // Insert at Front
        deque.addFirst(10);

        // Display Deque
        System.out.println("Deque : "
                + deque);

        // Remove Front Element
        deque.removeFirst();

        // Display Deque
        System.out.println("After removeFirst : "
                + deque);

        /*
        Output:

        Deque : [10, 20, 30]
        After removeFirst : [20, 30]

        */

    }
}