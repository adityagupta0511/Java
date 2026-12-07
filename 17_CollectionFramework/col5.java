// ---------------- LinkedList ----------------

/*

Definition:
-----------
LinkedList uses a Doubly Linked List
internally.

Features:
---------
1. Fast Insertion
2. Fast Deletion
3. Dynamic Size
4. Maintains Order

----------------------------------------------------------
Syntax:
----------------------------------------------------------

LinkedList<Type> obj = new LinkedList<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create LinkedList.
2. Add Elements.
3. Add First Element.
4. Add Last Element.
5. Remove First Element.
6. Display Result.

Time Complexity:
----------------
Insertion -> O(1)
Deletion  -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Music Playlist
2. Browser History
3. Undo Operation

*/

import java.util.LinkedList; // Import LinkedList

public class col5 {

    public static void main(String[] args) {

        // Create LinkedList
        LinkedList<String> cities =
                new LinkedList<>();

        // Add Elements
        cities.add("Delhi");
        cities.add("Lucknow");
        cities.add("Mumbai");

        // Add First Element
        cities.addFirst("Kolkata");

        // Add Last Element
        cities.addLast("Chennai");

        // Display LinkedList
        System.out.println("LinkedList : "
                + cities);

        // Remove First Element
        cities.removeFirst();

        // Display Updated LinkedList
        System.out.println("Updated LinkedList : "
                + cities);

        /*
        Output:

        LinkedList : [Kolkata, Delhi, Lucknow, Mumbai, Chennai]
        Updated LinkedList : [Delhi, Lucknow, Mumbai, Chennai]

        */
    }
}