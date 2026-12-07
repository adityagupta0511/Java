// ---------------- sleep() Method ----------------

/*

Definition:
-----------
sleep() pauses the execution of
current thread for a specified
time period.

Syntax:
-------

Thread.sleep(milliseconds);

Example:
--------

Thread.sleep(1000);

Meaning:
--------
Pause thread for 1 second.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Thread.
2. Start Thread.
3. Execute Loop.
4. Pause using sleep().
5. Display Output.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Animation
2. Games
3. Timers
4. Scheduling
5. Delayed Execution

*/

class SleepThread extends Thread {

    public void run() {

        for(int i = 1; i <= 5; i++) {

            try {

                // Pause Thread
                Thread.sleep(1000);
            }
            catch(Exception e) {

                System.out.println(e);
            }

            // Print Number
            System.out.println(i);
        }
    }
}

public class thread8 {

    public static void main(String[] args) {

        // Create Thread
        SleepThread t1 = new SleepThread();

        // Start Thread
        t1.start();

        /*
        Output:

        1
        2
        3
        4
        5

        (1 second delay between
        each number)

        */
    }
}