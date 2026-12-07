// ---------------- Inter Thread Communication ----------------

/*

Definition:
-----------
Inter Thread Communication allows
threads to communicate with each other.

Methods:
--------

wait()
------
Makes thread wait.

notify()
--------
Wakes one waiting thread.

notifyAll()
-----------
Wakes all waiting threads.

Important:
----------
Must be used inside synchronized block
or synchronized method.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Shared Object.
2. Use wait() to pause thread.
3. Use notify() to resume thread.
4. Synchronize Methods.
5. Execute Threads.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Producer Consumer Problem
2. Chat Applications
3. Banking Systems
4. Resource Sharing
5. Task Coordination

*/

class Shared {

    synchronized void display()
        throws Exception {

        System.out.println(
            "Waiting..."
        );

        wait();

        System.out.println(
            "Resumed..."
        );
    }

    synchronized void wakeUp() {

        System.out.println(
            "Notification Sent"
        );

        notify();
    }
}

public class thread18 {

    public static void main(String[] args)
        throws Exception {

        Shared obj = new Shared();

        Thread t1 = new Thread(() -> {

            try {

                obj.display();
            }
            catch(Exception e) {

                System.out.println(e);
            }
        });

        Thread t2 = new Thread(() -> {

            try {

                Thread.sleep(2000);

                obj.wakeUp();
            }
            catch(Exception e) {

                System.out.println(e);
            }
        });

        t1.start();
        t2.start();

        /*
        Output:

        Waiting...
        Notification Sent
        Resumed...

        */
    }
}