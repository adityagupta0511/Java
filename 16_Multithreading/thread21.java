// ---------------- Lambda Thread Creation ----------------

/*

Definition:
-----------
Lambda Expression provides a
shorter way to create threads.

Introduced In:
--------------
Java 8

Advantages:
-----------
1. Less Code
2. Better Readability
3. Faster Development

Syntax:
-------

Thread t = new Thread(() -> {

    // Task

});

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Lambda Expression.
2. Pass To Thread Constructor.
3. Start Thread.
4. Execute Task.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Modern Java Development
2. Multithreading
3. Functional Programming
4. Enterprise Applications
5. Concurrent Systems

*/

public class thread21 {

    public static void main(String[] args) {

        // Create Thread Using Lambda
        Thread t = new Thread(() -> {

            System.out.println(
                "Thread Using Lambda"
            );
        });

        // Start Thread
        t.start();

        /*
        Output:

        Thread Using Lambda

        */
    }
}