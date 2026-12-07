// ---------------- LinkedHashSet ----------------

/*

Definition:
-----------
LinkedHashSet stores unique elements and
maintains insertion order.

Features:
---------
1. No Duplicate Values
2. Maintains Insertion Order
3. Faster Searching than List

----------------------------------------------------------
Syntax:
----------------------------------------------------------

LinkedHashSet<Type> obj = new LinkedHashSet<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create LinkedHashSet.
2. Add Elements.
3. Add Duplicate Element.
4. Display Set.

Time Complexity:
----------------
add()      -> O(1)
remove()   -> O(1)
contains() -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Unique User Records
2. Browser History
3. Ordered Unique Data

*/

import java.util.LinkedHashSet; // Import LinkedHashSet

public class col10 {

    public static void main(String[] args) {

        // Create LinkedHashSet
        LinkedHashSet<String> cities =
                new LinkedHashSet<>();

        // Add Elements
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Lucknow");
        cities.add("Chennai");

        // Duplicate Ignored
        cities.add("Delhi");

        // Display LinkedHashSet
        System.out.println("LinkedHashSet : "
                + cities);

        /*
        Output:

        LinkedHashSet :
        [Delhi, Mumbai, Lucknow, Chennai]

        */

    }
}