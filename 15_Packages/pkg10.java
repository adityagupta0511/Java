// ---------------- Static Import in Java ----------------

/*

Definition:
-----------
Static Import is used to access
static variables and static methods
directly without using the class name.

Normally, we call static members
using the class name.

Example:
--------
Math.sqrt(25);
Math.pow(2, 3);

Using Static Import, we can call them directly.

Example:
--------
sqrt(25);
pow(2, 3);

----------------------------------------------------------
Syntax:
----------------------------------------------------------

import static packageName.ClassName.*;

Example:

import static java.lang.Math.*;

----------------------------------------------------------
Without Static Import:
----------------------------------------------------------

public class Demo {

    public static void main(String[] args) {

        System.out.println(Math.sqrt(25));
        System.out.println(Math.pow(2, 3));
    }
}

----------------------------------------------------------
With Static Import:
----------------------------------------------------------

import static java.lang.Math.*;

public class Demo {

    public static void main(String[] args) {

        System.out.println(sqrt(25));
        System.out.println(pow(2, 3));
    }
}

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Reduces Code Length
2. Improves Readability
3. Easy Access to Static Members
4. Useful in Mathematical Programs

----------------------------------------------------------
Disadvantages:
----------------------------------------------------------

1. May Reduce Code Clarity
2. Can Cause Naming Conflicts
3. Not Recommended Excessively

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import Static Members.
2. Call Static Methods Directly.
3. Perform Required Operation.
4. Display Result.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Mathematical Calculations
2. Scientific Applications
3. Competitive Programming
4. Utility Libraries
5. Testing Frameworks

*/

import static java.lang.Math.*;

public class pkg10 {

    public static void main(String[] args) {

        // Calculate Square Root
        double result1 = sqrt(25);

        // Calculate Power
        double result2 = pow(2, 3);

        // Print Square Root
        System.out.println("Square Root = " + result1);

        // Print Power
        System.out.println("Power = " + result2);

        /*
        Output:

        Square Root = 5.0
        Power = 8.0

        */
    }
}