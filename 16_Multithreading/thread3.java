// ---------------- Creating Thread using Runnable Interface ----------------

/*

Definition:
-----------
Runnable is an interface used
to create threads.

Why Runnable?
--------------
Java supports single inheritance.

Using Runnable allows a class to
inherit another class and still
create a thread.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class MyClass implements Runnable {

    public void run() {

        // Task

    }
}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Implement Runnable Interface.
2. Override run() method.
3. Create Runnable Object.
4. Pass Object to Thread Constructor.
5. Call start().

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Multitasking Applications
2. Banking Systems
3. Chat Applications
4. Web Applications
5. Enterprise Applications

*/

class MyRunnable implements Runnable {

    // Thread Task
    public void run() {
        System.out.println("Runnable Thread Running...");
    }
}

public class thread3 {

    public static void main(String[] args) {

        // Create Runnable Object
        MyRunnable obj = new MyRunnable();

        // Create Thread Object
        Thread t1 = new Thread(obj);

        // Start Thread
        t1.start();

        /*
        Output:

        Runnable Thread Running...

        */
    }
}