// ---------------- Creating Thread using Thread Class ----------------

/*

Definition:
-----------
Thread class is used to create
a new thread in Java.

To create a thread:

1. Extend Thread class
2. Override run() method
3. Call start() method

start() creates a new thread and
internally calls run().

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class MyThread extends Thread {

    public void run() {

        // Task

    }
}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------
1. Create a class that extends Thread.
2. Override run() method.
3. Create Thread Object.
4. Call start().
5. Execute task.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Background Tasks
2. File Downloading
3. Game Development
4. Web Servers
5. Real-Time Systems

*/

class MyThread extends Thread {

    // Thread Task
    public void run() {
        System.out.println("Thread is Running...");
    }
}

public class thread2 {

    public static void main(String[] args) {

        // Create Thread Object
        MyThread t1 = new MyThread();

        // Start Thread
        t1.start();

        /*
        Output:

        Thread is Running...

        */
    }
}