// ---------------- Static Synchronization ----------------

/*

Definition:
-----------
A static synchronized method
locks the Class Object instead
of the Object Instance.

Important:
----------
Normal Synchronization
locks Object.

Static Synchronization
locks Class.

Syntax:
-------

static synchronized void method() {

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Static Method.
2. Apply synchronized Keyword.
3. Call Method.
4. Lock Class Object.
5. Execute Safely.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Shared Counters
2. Utility Classes
3. Logging Systems
4. Database Connections
5. Global Resources

*/

class Demo {

    // Static Synchronized Method
    static synchronized void print() {

        for(int i = 1; i <= 5; i++) {

            System.out.println(i);
        }
    }
}

public class thread16 {

    public static void main(String[] args) {

        // Call Static Method
        Demo.print();

        /*
        Output:

        1
        2
        3
        4
        5

        */
    }
}