// ---------------- Synchronization ----------------

/*

Definition:
-----------
Synchronization allows only one
thread at a time to access a
shared resource.

Purpose:
--------
1. Prevent Race Condition
2. Prevent Data Inconsistency
3. Ensure Thread Safety

Keyword:
--------
synchronized

----------------------------------------------------------
Syntax:
----------------------------------------------------------

synchronized void methodName() {

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Shared Resource.
2. Create Multiple Threads.
3. Synchronize Shared Method.
4. Start Threads.
5. Execute Safely.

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
4. Database Operations
5. Multithreaded Applications

*/

class Table {

    // Synchronized Method
    synchronized void printTable(int n) {

        for(int i = 1; i <= 5; i++) {

            System.out.println(n * i);

            try {
                Thread.sleep(500);

            }
            catch(Exception e) {
                System.out.println(e);

            }
        }
    }
}

class Thread1 extends Thread {

    Table t;

    Thread1(Table t) {

        this.t = t;
    }

    public void run() {

        t.printTable(5);
    }
}

class Thread2 extends Thread {

    Table t;

    Thread2(Table t) {

        this.t = t;
    }

    public void run() {

        t.printTable(10);
    }
}

public class thread14 {

    public static void main(String[] args) {

        // Shared Object
        Table obj = new Table();

        // Create Threads
        Thread1 t1 = new Thread1(obj);
        Thread2 t2 = new Thread2(obj);

        // Start Threads
        t1.start();
        t2.start();

        /*
        Output:

        5
        10
        15
        20
        25

        10
        20
        30
        40
        50

        */
    }
}