// ---------------- Set Interface ----------------

/*

Definition:
-----------
Set stores unique elements only.

Features:
---------
1. No Duplicate Values
2. Unordered Data
3. Faster Searching

Implementing Classes:
---------------------
1. HashSet
2. LinkedHashSet
3. TreeSet

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Set<Type> obj = new HashSet<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Set.
2. Add Elements.
3. Add Duplicate Element.
4. Display Set.

Time Complexity:
----------------
add() -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Unique User IDs
2. Unique Product Codes
3. Unique Email Storage

*/

import java.util.HashSet; // Import HashSet
import java.util.Set;     // Import Set

public class col8 {

    public static void main(String[] args) {

        // Create Set
        Set<Integer> set =
                new HashSet<>();

        // Add Elements
        set.add(10);
        set.add(20);
        set.add(30);

        // Duplicate Ignored
        set.add(10);

        // Display Set
        System.out.println("Set : "
                + set);

        /*
        Output:

        Set : [10, 20, 30]

        */
    }
}