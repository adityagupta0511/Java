// ---------------- Vector and Stack ----------------

/*

Definition:
-----------
Vector is a synchronized dynamic array.

Stack is a child class of Vector.

Stack follows:

LIFO
-----
Last In First Out

Important Stack Methods:
------------------------
1. push()
2. pop()
3. peek()

Features:
---------
1. Dynamic Size
2. Thread Safe
3. Allows Duplicates

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Vector.
2. Add Elements.
3. Create Stack.
4. Push Elements.
5. Pop Element.
6. Display Result.

Time Complexity:
----------------
push() -> O(1)
pop()  -> O(1)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Undo Operation
2. Browser Back Button
3. Expression Evaluation

*/

import java.util.Stack;   // Import Stack
import java.util.Vector;  // Import Vector

public class col7 {

    public static void main(String[] args) {

        // Create Vector
        Vector<String> names =
                new Vector<>();

        // Add Elements
        names.add("Rahul");
        names.add("Aman");
        names.add("Vikas");

        // Display Vector
        System.out.println("Vector : "
                + names);

        // Create Stack
        Stack<Integer> stack =
                new Stack<>();

        // Push Elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // Display Stack
        System.out.println("Stack : "
                + stack);

        // Remove Top Element
        stack.pop();

        // Display Top Element
        System.out.println("Top Element : "
                + stack.peek());

        /*
        Output:

        Vector : [Rahul, Aman, Vikas]

        Stack : [10, 20, 30]

        Top Element : 20

        */
    }
}