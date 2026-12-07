// ---------------- ArrayList vs LinkedList ----------------

/*

Definition:
-----------
ArrayList and LinkedList are the most
commonly used List implementations.

ArrayList:
-----------
1. Uses Dynamic Array
2. Fast Access
3. Slow Insertion/Deletion

LinkedList:
------------
1. Uses Doubly Linked List
2. Slow Access
3. Fast Insertion/Deletion

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create ArrayList.
2. Create LinkedList.
3. Add Elements.
4. Display Both Collections.

Time Complexity:
----------------

ArrayList:
get() -> O(1)

LinkedList:
get() -> O(n)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Student Records
2. Product Lists
3. Browser History
4. Playlist Management

*/

import java.util.ArrayList;   // Import ArrayList
import java.util.LinkedList;  // Import LinkedList

public class col6 {

    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<Integer> arrayList =
                new ArrayList<>();

        // Create LinkedList
        LinkedList<Integer> linkedList =
                new LinkedList<>();

        // Add Elements
        arrayList.add(100);
        arrayList.add(200);
        arrayList.add(300);

        // Add Elements
        linkedList.add(100);
        linkedList.add(200);
        linkedList.add(300);

        // Display ArrayList
        System.out.println("ArrayList : "
                + arrayList);

        // Display LinkedList
        System.out.println("LinkedList : "
                + linkedList);

        /*
        Output:

        ArrayList : [100, 200, 300]
        LinkedList : [100, 200, 300]

        */
    }
}