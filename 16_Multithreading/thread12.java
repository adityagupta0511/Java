// ---------------- Daemon Thread ----------------

/*

Definition:
-----------
A Daemon Thread is a background
thread that supports User Threads.

Examples:
---------
1. Garbage Collector
2. Auto Save Service
3. Background Monitoring

Important Methods:
------------------

setDaemon(true)
--------------
Makes Thread Daemon.

isDaemon()
----------
Checks Daemon Status.

Rule:
-----
setDaemon(true) must be called
before start().

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Thread.
2. Set Daemon Status.
3. Start Thread.
4. Check Daemon Property.
5. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Garbage Collection
2. Monitoring Systems
3. Background Services
4. Auto Save Features
5. Logging Systems

*/

class DaemonThread extends Thread {

    public void run() {

        if(Thread.currentThread()
                 .isDaemon()) {

            System.out.println(
                "Daemon Thread"
            );
        }
        else {

            System.out.println(
                "User Thread"
            );
        }
    }
}

public class thread12 {

    public static void main(String[] args) {

        // Create Thread
        DaemonThread t1 =
            new DaemonThread();

        // Make Daemon Thread
        t1.setDaemon(true);

        // Start Thread
        t1.start();

        /*
        Output:

        Daemon Thread

        */
    }
}