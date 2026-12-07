// ---------------- Thread Lifecycle ----------------

/*

Definition:
-----------
A Thread passes through different
states during its execution.

Thread States:
--------------

1. NEW
   Thread object created.

2. RUNNABLE
   Ready to run.

3. BLOCKED
   Waiting for lock.

4. WAITING
   Waiting indefinitely.

5. TIMED_WAITING
   Waiting for specified time.

6. TERMINATED
   Thread execution completed.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Thread Object.
2. Check Current State.
3. Start Thread.
4. Check State Again.
5. Observe Lifecycle.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Thread Management
2. Operating Systems
3. Multitasking Applications
4. Real-Time Systems
5. Server Applications

*/

class LifeCycleThread extends Thread {

    public void run() {
        System.out.println("Thread Running...");
    }
}

public class thread5 {

    public static void main(String[] args) {

        // Create Thread
        LifeCycleThread t1 = new LifeCycleThread();

        // State Before Start
        System.out.println("Before Start : " + t1.getState());

        // Start Thread
        t1.start();

        // State After Start
        System.out.println("After Start : " + t1.getState());

        /*
        Output:

        Before Start : NEW
        After Start : RUNNABLE

        */
    }
}