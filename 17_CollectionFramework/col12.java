// ---------------- Queue Interface ----------------

/*

Definition:
-----------
Queue follows FIFO:

FIFO
----
First In First Out

Important Methods:
------------------
1. offer()
2. poll()
3. peek()

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Queue<Type> obj = new LinkedList<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Queue.
2. Insert Elements.
3. Remove Front Element.
4. Display Queue.

Time Complexity:
----------------
offer() -> O(1)
poll()  -> O(1)
peek()  -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Ticket Booking System
2. Printer Queue
3. CPU Scheduling

*/

import java.util.LinkedList; // Import LinkedList
import java.util.Queue;      // Import Queue

public class col12 {

    public static void main(String[] args) {

        // Create Queue
        Queue<Integer> queue =
                new LinkedList<>();

        // Insert Elements
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        // Display Queue
        System.out.println("Queue : "
                + queue);

        // Remove Front Element
        queue.poll();

        // Display Queue
        System.out.println("After Poll : "
                + queue);

        // Display Front Element
        System.out.println("Front Element : "
                + queue.peek());

        /*
        Output:

        Queue : [10, 20, 30]
        After Poll : [20, 30]
        Front Element : 20

        */

    }
}