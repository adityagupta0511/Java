// ---------------- Thread Pool Executor ----------------

/*

Definition:
-----------
Thread Pool is a collection of
pre-created threads used to execute
multiple tasks efficiently.

Advantages:
-----------
1. Better Performance
2. Reduced Thread Creation Cost
3. Efficient Resource Management

Classes:
--------

ExecutorService
Executors

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Thread Pool.
2. Submit Tasks.
3. Execute Tasks.
4. Shutdown Pool.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Web Servers
2. Banking Systems
3. Enterprise Applications
4. Background Processing
5. Task Scheduling

*/

import java.util.concurrent.*;

public class thread20 {

    public static void main(String[] args) {

        // Create Thread Pool
        ExecutorService service =
            Executors.newFixedThreadPool(3);

        // Task 1
        service.execute(() -> {

            System.out.println(
                "Task 1 Executed"
            );
        });

        // Task 2
        service.execute(() -> {

            System.out.println(
                "Task 2 Executed"
            );
        });

        // Shutdown Pool
        service.shutdown();

        /*
        Output:

        Task 1 Executed
        Task 2 Executed

        */
    }
}