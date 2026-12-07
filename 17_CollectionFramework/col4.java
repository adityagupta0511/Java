// ---------------- ArrayList ----------------

/*

Definition:
-----------
ArrayList is a dynamic array in Java.

Features:
---------
1. Dynamic Size
2. Fast Access
3. Allows Duplicates
4. Maintains Insertion Order

----------------------------------------------------------
Syntax:
----------------------------------------------------------

ArrayList<Type> obj = new ArrayList<>();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create ArrayList.
2. Add Elements.
3. Access Element.
4. Remove Element.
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
1. Student Records
2. Product Lists
3. Shopping Cart

*/

import java.util.ArrayList; // Import ArrayList

public class col4 {

    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<Integer> numbers =
                new ArrayList<>();

        // Add Elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        // Display ArrayList
        System.out.println("ArrayList : "
                + numbers);

        // Access First Element
        System.out.println("First Element : "
                + numbers.get(0));

        // Remove Element
        numbers.remove(1);

        // Display Updated ArrayList
        System.out.println("Updated ArrayList : "
                + numbers);

        /*
        Output:

        ArrayList : [10, 20, 30]
        First Element : 10
        Updated ArrayList : [10, 30]

        */
    }
}