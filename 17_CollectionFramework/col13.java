// ---------------- PriorityQueue ----------------

/*

Definition:
-----------
PriorityQueue stores elements according
to priority.

By Default:
-----------
Smallest Element gets Highest Priority.

Features:
---------
1. Uses Heap Internally
2. Sorted Retrieval
3. Faster Processing

----------------------------------------------------------
Syntax:
----------------------------------------------------------

PriorityQueue<Type> obj =
        new PriorityQueue<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create PriorityQueue.
2. Add Elements.
3. Display Queue.
4. Remove Highest Priority Element.
5. Display Result.

Time Complexity:
----------------
offer() -> O(log n)
poll()  -> O(log n)
peek()  -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. CPU Scheduling
2. Dijkstra Algorithm
3. Task Management System

*/

import java.util.PriorityQueue; // Import PriorityQueue

public class col13 {

    public static void main(String[] args) {

        // Create PriorityQueue
        PriorityQueue<Integer> pq =
                new PriorityQueue<>();

        // Add Elements
        pq.offer(50);
        pq.offer(10);
        pq.offer(30);
        pq.offer(20);

        // Display Queue
        System.out.println("PriorityQueue : "
                + pq);

        // Display Highest Priority
        System.out.println("Top Element : "
                + pq.peek());

        // Remove Highest Priority
        pq.poll();

        // Display Queue
        System.out.println("After Poll : "
                + pq);

        /*
        Output:

        PriorityQueue : [10, 20, 30, 50]
        Top Element : 10
        After Poll : [20, 50, 30]

        */

    }
}