// ---------------- Collection Interface ----------------

/*

Definition:
-----------
Collection is the root interface of
the Collection Framework.

It is the parent interface of:

1. List
2. Set
3. Queue

Common Methods:
---------------
1. add()
2. remove()
3. size()
4. clear()
5. contains()
6. isEmpty()

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Collection<Type> obj = new ArrayList<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Collection Object.
2. Add Elements.
3. Display Elements.
4. Check Size.
5. Remove Element.
6. Display Updated Collection.

Time Complexity:
----------------
add()       -> O(1)
contains()  -> O(n)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Dynamic Data Storage
2. Student Records
3. Product Management
4. Employee Records

*/

import java.util.ArrayList;   // Import ArrayList
import java.util.Collection;  // Import Collection

public class col2 {

    public static void main(String[] args) {

        // Create Collection
        Collection<String> fruits = new ArrayList<>();

        // Add Elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        // Display Collection
        System.out.println("Collection : " + fruits);

        // Display Size
        System.out.println("Size : " + fruits.size());

        // Check Element
        System.out.println("Contains Mango : "
                + fruits.contains("Mango"));

        // Remove Element
        fruits.remove("Banana");

        // Display Updated Collection
        System.out.println("Updated Collection : "
                + fruits);

        /*
        Output:

        Collection : [Apple, Banana, Mango]
        Size : 3
        Contains Mango : true
        Updated Collection : [Apple, Mango]

        */
    }
}