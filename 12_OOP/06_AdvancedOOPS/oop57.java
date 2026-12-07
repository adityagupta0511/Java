// ---------------- equals() Method in Java ----------------

/*

Definition:
-----------
equals() is a Method of the Object Class.

It is used to compare the contents
of two Objects.

Package:
--------
java.lang.Object

----------------------------------------------------------
Why equals()?
----------------------------------------------------------

The == operator compares Object References.

equals() compares Object Contents.

----------------------------------------------------------
Difference:
----------------------------------------------------------

==       -> Reference Comparison

equals() -> Content Comparison

----------------------------------------------------------
Syntax:
----------------------------------------------------------

object1.equals(object2);

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Objects.
2. Compare using ==.
3. Compare using equals().
4. Display Results.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. User Authentication
2. String Comparison
3. Object Comparison
4. Collection Framework
5. Database Applications

*/

public class oop57 {

    public static void main(String[] args) {

        // String Objects
        String s1 = new String("Java");

        String s2 = new String("Java");



        // Reference Comparison
        System.out.println("Using == :");

        System.out.println(s1 == s2);



        // Content Comparison
        System.out.println("\nUsing equals() :");

        System.out.println(s1.equals(s2));



        /*
        Output:

        Using == :
        false

        Using equals() :
        true

        */
    }
}