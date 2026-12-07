// ---------------- Iterator ----------------

/*

Definition:
-----------
Iterator is used to traverse
Collection elements one by one.

Important Methods:
------------------
1. hasNext()
2. next()
3. remove()

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Iterator<Type> itr =
        collection.iterator();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Collection.
2. Get Iterator Object.
3. Traverse Elements.
4. Display Elements.

Time Complexity:
----------------
Traversal -> O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Collection Traversal
2. Data Processing
3. Searching Operations

*/

import java.util.ArrayList; // Import ArrayList
import java.util.Iterator;  // Import Iterator

public class col16 {

    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<String> list =
                new ArrayList<>();

        // Add Elements
        list.add("Java");
        list.add("Python");
        list.add("C++");

        // Create Iterator
        Iterator<String> itr =
                list.iterator();

        // Traverse Collection
        while (itr.hasNext()) {

            // Display Element
            System.out.println(itr.next());
        }

        /*
        Output:

        Java
        Python
        C++

        */

    }
}