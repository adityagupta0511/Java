// ---------------- String Basics in Java ----------------

/*

Definition:
-----------
A String is a sequence of characters
enclosed within double quotes.

Examples:
---------
"Java"
"Programming"
"Hello World"

Topics Covered:
---------------
1. Ways to Create String
2. String Constant Pool (SCP)
3. String Immutable
4. String Interning

----------------------------------------------------------
1. Ways to Create String
----------------------------------------------------------

Method 1:
----------
Using String Literal
String s1 = "Java";
Stored inside String Constant Pool.

Method 2:
----------
Using new Keyword
String s2 = new String("Java");
Stored inside Heap Memory.

----------------------------------------------------------
2. String Constant Pool (SCP)
----------------------------------------------------------

SCP is a special memory area where
String literals are stored.

Example:

String a = "Java";
String b = "Java";

Only one object is created.

Both variables refer to the same object.

a == b

Output:
true

----------------------------------------------------------
3. String Immutability
----------------------------------------------------------

Immutable means:

"Cannot Be Changed"

Once a String object is created,
its value cannot be modified.

Example:

String s = "Hello";
s.concat(" World");

Original String remains unchanged.

A new String object is created.

----------------------------------------------------------
4. String Interning
----------------------------------------------------------

intern() method returns the reference
from the String Constant Pool.

Example:

String s1 = new String("Java");
String s2 = s1.intern();
String s3 = "Java";

s2 == s3

Output:
true

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Strings using Literal and new.
2. Compare SCP references.
3. Demonstrate String immutability.
4. Demonstrate intern() method.
5. Display results.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Memory Optimization
2. Text Processing
3. Data Storage
4. User Input Handling
5. String Manipulation

*/

public class str1 {

    public static void main(String[] args) {

        //----------- Ways to Create String -------------------
        
        // Create String using Literal
        String s1 = "Java";

        // Create String using new Keyword
        String s2 = new String("Programming");

        // Display Literal String
        System.out.println("Using String Literal:");
        System.out.println(s1);

        // Display Heap String
        System.out.println("\nUsing new Keyword:");
        System.out.println(s2);



        // -------------- String Constant Pool (SCP) -----------------

        // SCP Object
        String a = "Java";

        // Reuse SCP Object
        String b = "Java";

        // Display SCP Result
        System.out.println("\nSCP Example:");

        // Compare References
        System.out.println("a == b : " + (a == b));



        //------------- String Immutability --------------------
        
        // Original String
        String str = "Hello";

        // Creates New Object
        str.concat(" World");

        // Display Result
        System.out.println("\nImmutable Example:");

        // Original String Unchanged
        System.out.println(str);



        // ---------------- String Interning --------------------

        // Heap Object
        String x = new String("Java");

        // Get SCP Reference
        String y = x.intern();

        // SCP Object
        String z = "Java";

        // Display Intern Result
        System.out.println("\nIntern Example:");

        // Compare SCP References
        System.out.println("y == z : " + (y == z));



        /*
        Output:

        Using String Literal:
        Java

        Using new Keyword:
        Programming

        SCP Example:
        a == b : true

        Immutable Example:
        Hello

        Intern Example:
        y == z : true

        */
    }
}