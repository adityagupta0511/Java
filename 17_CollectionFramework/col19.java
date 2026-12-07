// ---------------- Collections Class ----------------

/*

Definition:
-----------
Collections is a utility class
used for Collection operations.

Important Methods:
------------------
1. sort()
2. reverse()
3. max()
4. min()
5. shuffle()

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create List.
2. Add Elements.
3. Perform Operations.
4. Display Result.

Time Complexity:
----------------
sort() -> O(n log n)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Data Sorting
2. Data Reversing
3. Random Arrangement

*/

import java.util.ArrayList;
import java.util.Collections;

public class col19 {

    public static void main(String[] args) {

        // Create List
        ArrayList<Integer> list =
                new ArrayList<>();

        // Add Elements
        list.add(30);
        list.add(10);
        list.add(20);

        // Sort List
        Collections.sort(list);

        System.out.println("Sorted : "
                + list);

        // Reverse List
        Collections.reverse(list);

        System.out.println("Reverse : "
                + list);

        // Maximum Element
        System.out.println("Max : "
                + Collections.max(list));

        // Minimum Element
        System.out.println("Min : "
                + Collections.min(list));

        /*
        Output:

        Sorted : [10, 20, 30]
        Reverse : [30, 20, 10]
        Max : 30
        Min : 10

        */

    }
}