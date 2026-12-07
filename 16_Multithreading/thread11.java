// ---------------- interrupt() Method ----------------

/*

Definition:
-----------
interrupt() interrupts a sleeping
or waiting thread.

Purpose:
--------
Used to stop or signal a thread.

Syntax:
-------

threadName.interrupt();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Thread.
2. Put Thread to Sleep.
3. Start Thread.
4. Call interrupt().
5. Handle Interrupted Exception.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Task Cancellation
2. Thread Control
3. Background Services
4. Server Applications
5. Resource Management

*/

class InterruptThread extends Thread {

    public void run() {

        try {

            // Sleep for 5 Seconds
            Thread.sleep(5000);

            System.out.println(
                "Thread Completed"
            );
        }
        catch(Exception e) {

            System.out.println(
                "Thread Interrupted"
            );
        }
    }
}

public class thread11 {

    public static void main(String[] args) {

        // Create Thread
        InterruptThread t1 =
            new InterruptThread();

        // Start Thread
        t1.start();

        // Interrupt Thread
        t1.interrupt();

        /*
        Output:

        Thread Interrupted

        */
    }
}