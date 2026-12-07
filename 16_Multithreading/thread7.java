// ---------------- isAlive() Method ----------------

/*

Definition:
-----------
isAlive() checks whether a thread
is running or not.

Return Values:
--------------

true
----
Thread is running.

false
-----
Thread is not running.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

threadName.isAlive();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Thread.
2. Check isAlive() before start.
3. Start Thread.
4. Check isAlive() after start.
5. Display Result.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Thread Monitoring
2. Background Tasks
3. Thread Management
4. Server Applications
5. Scheduling Systems

*/

class AliveThread extends Thread {

    public void run() {
        System.out.println("Thread Running...");
    }
}

public class thread7 {

    public static void main(String[] args) {

        // Create Thread
        AliveThread t1 = new AliveThread();

        // Before Start
        System.out.println(t1.isAlive());

        // Start Thread
        t1.start();

        // After Start
        System.out.println(t1.isAlive());

        /*
        Output:

        false
        true

        */
    }
}