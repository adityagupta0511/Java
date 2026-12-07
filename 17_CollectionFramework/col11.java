// ---------------- TreeSet ----------------

/*

Definition:
-----------
TreeSet stores unique elements in
sorted order.

Features:
---------
1. No Duplicate Values
2. Automatically Sorted
3. Uses Red-Black Tree

----------------------------------------------------------
Syntax:
----------------------------------------------------------

TreeSet<Type> obj = new TreeSet<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create TreeSet.
2. Add Elements.
3. Display Sorted Data.

Time Complexity:
----------------
add()      -> O(log n)
remove()   -> O(log n)
contains() -> O(log n)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Ranking System
2. Leaderboard
3. Sorted Employee IDs

*/

import java.util.TreeSet; // Import TreeSet

public class col11 {

    public static void main(String[] args) {

        // Create TreeSet
        TreeSet<Integer> numbers =
                new TreeSet<>();

        // Add Elements
        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        // Display Sorted TreeSet
        System.out.println("TreeSet : "
                + numbers);

        /*
        Output:

        TreeSet : [10, 20, 30, 50]

        */

    }
}