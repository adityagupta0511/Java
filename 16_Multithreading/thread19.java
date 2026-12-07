// ---------------- Deadlock ----------------

/*

Definition:
-----------
Deadlock occurs when two or more
threads wait for each other forever.

Result:
-------
Program gets stuck.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Two Resources.
2. Thread-1 Locks Resource A.
3. Thread-2 Locks Resource B.
4. Both Wait for Each Other.
5. Deadlock Occurs.

Time Complexity:
----------------
Infinite Waiting

Space Complexity:
-----------------
O(1)

Applications:
-------------
Used to understand synchronization
problems in concurrent systems.

*/

class ResourceA {

}

class ResourceB {

}

public class thread19 {

    public static void main(String[] args) {

        ResourceA a =
            new ResourceA();

        ResourceB b =
            new ResourceB();

        Thread t1 = new Thread(() -> {

            synchronized(a) {

                System.out.println(
                    "Thread 1 Locked A"
                );

                synchronized(b) {

                    System.out.println(
                        "Thread 1 Locked B"
                    );
                }
            }
        });

        Thread t2 = new Thread(() -> {

            synchronized(b) {

                System.out.println(
                    "Thread 2 Locked B"
                );

                synchronized(a) {

                    System.out.println(
                        "Thread 2 Locked A"
                    );
                }
            }
        });

        t1.start();
        t2.start();

        /*
        Output:

        Program May Hang Due To Deadlock

        */
    }
}