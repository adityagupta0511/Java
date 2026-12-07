// ---------------- Synchronized Block ----------------

/*

Definition:
-----------
A Synchronized Block locks only
a specific section of code.

Advantage:
----------
Better performance because
entire method is not locked.

Syntax:
-------

synchronized(object) {

    // Critical Section

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Object.
2. Create Synchronized Block.
3. Lock Required Section.
4. Execute Protected Code.
5. Release Lock.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Systems
2. File Handling
3. Shared Resources
4. Database Access
5. Concurrent Applications

*/

class Display {

    void show() {

        synchronized(this) {

            for(int i = 1; i <= 5; i++) {

                System.out.println(i);
            }
        }
    }
}

public class thread15 {

    public static void main(String[] args) {

        // Create Object
        Display d =
            new Display();

        // Call Method
        d.show();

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