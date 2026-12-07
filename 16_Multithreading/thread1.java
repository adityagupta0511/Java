// ---------------- Introduction to Multithreading ----------------

/*

Definition:
-----------
Multithreading is a process of
executing multiple threads
simultaneously within a program.

A Thread is the smallest unit of
execution inside a process.

Multithreading improves performance
by allowing multiple tasks to run
concurrently.

Examples:
---------
1. Gaming Applications
2. Video Streaming
3. Chat Applications
4. Web Servers
5. Online Banking Systems

Advantages:
-----------
1. Faster Execution
2. Better CPU Utilization
3. Responsive Applications
4. Parallel Processing
5. Efficient Resource Sharing

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class MyThread extends Thread {

    public void run() {

        // Task to execute

    }
}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Thread Class.
2. Override run() Method.
3. Create Thread Object.
4. Start Thread using start().
5. Execute Task.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Gaming Systems
2. Web Applications
3. Operating Systems
4. Banking Applications
5. Real-Time Systems

*/

public class thread1 {

    // Method to Display Message
    static void show() {
        System.out.println("Multithreading in Java");
    }

    public static void main(String[] args) {

        // Method Call
        show();

        /*
        Output:

        Multithreading in Java

        */
    }
}