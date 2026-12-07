// ---------------- join() Method ----------------

/*

Definition:
-----------
join() makes one thread wait until
another thread finishes execution.

Purpose:
--------
Ensures that a thread completes
before continuing further execution.

Syntax:
-------

threadName.join();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Thread.
2. Start Thread.
3. Call join().
4. Wait for Thread Completion.
5. Execute Remaining Statements.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Task Synchronization
2. File Processing
3. Banking Systems
4. Report Generation
5. Multithreaded Applications

*/

class JoinThread extends Thread {

    public void run() {

        for(int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}

public class thread9 {

    public static void main(String[] args)
        throws Exception {

        // Create Thread
        JoinThread t1 = new JoinThread();

        // Start Thread
        t1.start();

        // Wait for Completion
        t1.join();

        // Execute After Thread Ends
        System.out.println("Main Thread Ends");

        /*
        Output:

        1
        2
        3
        4
        5
        Main Thread Ends

        */
    }
}