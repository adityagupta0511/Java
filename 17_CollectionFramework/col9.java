// ---------------- HashSet ----------------

/*

Definition:
-----------
HashSet stores unique elements.

Features:
---------
1. No Duplicate Values
2. Unordered Data
3. Fast Performance

----------------------------------------------------------
Syntax:
----------------------------------------------------------

HashSet<Type> obj = new HashSet<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create HashSet.
2. Add Elements.
3. Add Duplicate Value.
4. Display Result.

Time Complexity:
----------------
add() -> O(1)
remove() -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Unique Usernames
2. Unique Product IDs
3. Unique Employee IDs

*/

import java.util.HashSet; // Import HashSet

public class col9 {

    public static void main(String[] args) {

        // Create HashSet
        HashSet<String> courses =
                new HashSet<>();

        // Add Elements
        courses.add("Java");
        courses.add("Python");
        courses.add("C++");

        // Duplicate Ignored
        courses.add("Java");

        // Display HashSet
        System.out.println("HashSet : "
                + courses);

        /*
        Output:

        HashSet : [Java, Python, C++]

        */

    }
}