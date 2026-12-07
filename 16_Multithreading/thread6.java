// ---------------- Thread Naming ----------------

/*

Definition:
-----------
Every thread has a name.

Important Methods:
------------------

1. getName()
   Returns thread name.

2. setName()
   Changes thread name.

3. currentThread()
   Returns currently executing thread.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Thread.
2. Set Thread Name.
3. Start Thread.
4. Get Thread Name.
5. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Debugging
2. Logging
3. Monitoring
4. Server Applications
5. Thread Tracking

*/

class NameThread extends Thread {

    public void run() {
        System.out.println("Running Thread : " + Thread.currentThread().getName());
    }
}

public class thread6 {

    public static void main(String[] args) {

        // Create Thread
        NameThread t1 = new NameThread();

        // Set Name
        t1.setName("MyThread");

        // Start Thread
        t1.start();

        // Get Name
        System.out.println("Thread Name : " + t1.getName());

        /*
        Output:

        Thread Name : MyThread
        Running Thread : MyThread

        */
    }
}