// ---------------- yield() Method ----------------

/*

Definition:
-----------
yield() temporarily pauses the
currently executing thread.

Purpose:
--------
Gives other threads a chance
to execute.

Note:
-----
yield() does not guarantee that
another thread will execute.

Syntax:
-------

Thread.yield();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Thread.
2. Execute Loop.
3. Call yield().
4. Allow Scheduler Decision.
5. Continue Execution.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Thread Scheduling
2. CPU Sharing
3. Multitasking Systems
4. Performance Tuning
5. Concurrent Applications

*/

class YieldThread extends Thread {

    public void run() {

        for(int i = 1; i <= 5; i++) {

            // Give Chance to Other Threads
            Thread.yield();

            System.out.println(i);
        }
    }
}

public class thread10 {

    public static void main(String[] args) {

        // Create Thread
        YieldThread t1 = new YieldThread();

        // Start Thread
        t1.start();

        /*
        Output:

        1
        2
        3
        4
        5

        (Output may vary)

        */
    }
}