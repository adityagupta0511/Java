// ---------------- start() vs run() ----------------

/*

Definition:
-----------

start():
--------
Creates a new thread and then
calls run() internally.

run():
------
Acts like a normal method call.
No new thread is created.

Difference:
-----------

start()
-------
Creates New Thread

run()
-----
No New Thread

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Thread Class.
2. Override run() Method.
3. Create Object.
4. Call start().
5. Call run().
6. Observe Difference.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
Understanding thread execution.

*/

class DemoThread extends Thread {

    public void run() {

        System.out.println(
            Thread.currentThread().getName()
        );
    }
}

public class thread4 {

    public static void main(String[] args) {

        // Create Object
        DemoThread t1 = new DemoThread();

        // New Thread Created
        t1.start();

        // Normal Method Call
        t1.run();

        /*
        Output:

        Thread-0
        main

        */
    }
}