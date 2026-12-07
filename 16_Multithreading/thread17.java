// ---------------- Race Condition ----------------

/*

Definition:
-----------
Race Condition occurs when multiple
threads access and modify the same
shared data simultaneously.

Result:
-------
Unexpected or incorrect output.

Solution:
---------
Use Synchronization.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Shared Variable.
2. Create Multiple Threads.
3. Modify Shared Variable.
4. Start Threads.
5. Observe Incorrect Result.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Systems
2. Ticket Booking Systems
3. Inventory Management
4. Shared Counters
5. Database Transactions

*/

class Counter {

    int count = 0;

    // Increment Counter
    void increment() {

        count++;
    }
}

public class thread17 {

    public static void main(String[] args)
        throws Exception {

        // Shared Object
        Counter c = new Counter();

        // Thread 1
        Thread t1 = new Thread(() -> {

            for(int i = 1; i <= 1000; i++) {

                c.increment();
            }
        });

        // Thread 2
        Thread t2 = new Thread(() -> {

            for(int i = 1; i <= 1000; i++) {

                c.increment();
            }
        });

        // Start Threads
        t1.start();
        t2.start();

        // Wait for Completion
        t1.join();
        t2.join();

        // Display Result
        System.out.println(
            "Count = " + c.count
        );

        /*
        Output:

        Count = 1987

        OR

        Count = 2000

        (Output may vary)

        */
    }
}