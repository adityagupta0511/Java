// ---------------- List Interface ----------------

/*

Definition:
-----------
List is an interface that stores:

1. Ordered Elements
2. Duplicate Values
3. Index Based Data

Implementing Classes:
---------------------
1. ArrayList
2. LinkedList
3. Vector
4. Stack

----------------------------------------------------------
Syntax:
----------------------------------------------------------

List<Type> obj = new ArrayList<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create List.
2. Add Elements.
3. Access Element.
4. Update Element.
5. Display Result.

Time Complexity:
----------------
get() -> O(1)
add() -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Student Lists
2. Shopping Cart
3. Contact List

*/

import java.util.ArrayList; // Import ArrayList
import java.util.List;      // Import List

public class col3 {

    public static void main(String[] args) {

        // Create List
        List<String> languages = new ArrayList<>();

        // Add Elements
        languages.add("Java");
        languages.add("Python");
        languages.add("C++");

        // Display List
        System.out.println("List : " + languages);

        // Access Element
        System.out.println("Index 1 : "
                + languages.get(1));

        // Update Element
        languages.set(2, "JavaScript");

        // Display Updated List
        System.out.println("Updated List : "
                + languages);

        /*
        Output:

        List : [Java, Python, C++]
        Index 1 : Python
        Updated List : [Java, Python, JavaScript]

        */
    }
}