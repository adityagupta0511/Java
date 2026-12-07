// ---------------- HashMap ----------------

/*

Definition:
-----------
HashMap stores data in
Key-Value pairs.

Features:
---------
1. Unique Keys
2. Duplicate Values Allowed
3. Fast Searching
4. Unordered Data

Important Methods:
------------------
1. put()
2. get()
3. remove()
4. containsKey()

----------------------------------------------------------
Syntax:
----------------------------------------------------------

HashMap<Key, Value> obj =
        new HashMap<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create HashMap.
2. Insert Data.
3. Access Data.
4. Remove Data.
5. Display Result.

Time Complexity:
----------------
put() -> O(1)
get() -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Student Database
2. Employee Records
3. Banking Systems
4. Product Catalog

*/

import java.util.HashMap; // Import HashMap

public class col20 {

    public static void main(String[] args) {

        // Create HashMap
        HashMap<Integer, String> students =
                new HashMap<>();

        // Insert Data
        students.put(101, "Aditya");
        students.put(102, "Rahul");
        students.put(103, "Aman");

        // Display HashMap
        System.out.println("HashMap : "
                + students);

        // Access Value
        System.out.println("Roll 102 : "
                + students.get(102));

        // Check Key
        System.out.println("Contains Key 101 : "
                + students.containsKey(101));

        // Remove Entry
        students.remove(103);

        // Display Updated HashMap
        System.out.println("Updated HashMap : "
                + students);

        /*
        Output:

        HashMap : {101=Aditya, 102=Rahul, 103=Aman}
        Roll 102 : Rahul
        Contains Key 101 : true
        Updated HashMap : {101=Aditya, 102=Rahul}

        */

    }
}