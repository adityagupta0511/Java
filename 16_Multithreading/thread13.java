// ---------------- Thread Priority ----------------

/*

Definition:
-----------
Thread Priority determines the
importance of a thread.

The Thread Scheduler may use
priority to decide which thread
gets CPU time first.

Priority Range:
---------------

MIN_PRIORITY  = 1
NORM_PRIORITY = 5
MAX_PRIORITY  = 10

Default Priority:
-----------------
5 (NORM_PRIORITY)

Important Methods:
------------------

setPriority()
-------------
Sets thread priority.

getPriority()
-------------
Returns thread priority.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Two Threads.
2. Set Different Priorities.
3. Start Threads.
4. Display Priority Values.
5. Observe Execution.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Gaming Applications
2. Operating Systems
3. Real-Time Systems
4. Background Services
5. Task Scheduling

*/

class PriorityThread extends Thread {

    public void run() {

        System.out.println(
            Thread.currentThread().getName()
            + " Priority : "
            + Thread.currentThread()
                    .getPriority()
        );
    }
}

public class thread13 {

    public static void main(String[] args) {

        // Create Threads
        PriorityThread t1 =
            new PriorityThread();

        PriorityThread t2 =
            new PriorityThread();

        // Set Names
        t1.setName("High Priority");
        t2.setName("Low Priority");

        // Set Priorities
        t1.setPriority(10);
        t2.setPriority(1);

        // Start Threads
        t1.start();
        t2.start();

        /*
        Output:

        High Priority Priority : 10
        Low Priority Priority : 1

        (Order may vary)

        */
    }
}