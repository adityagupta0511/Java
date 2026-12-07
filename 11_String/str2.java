// ---------------- String Operations in Java ----------------

/*

Definition:
-----------
String Operations are used to manipulate,
compare and combine Strings.

Topics Covered:
---------------
1. Concatenation
2. String Comparison
3. equalsIgnoreCase()
4. compareTo()

----------------------------------------------------------
1. Concatenation
----------------------------------------------------------

Concatenation means joining two or more
Strings together.

Methods:
--------

1. Using + Operator
String s = "Java" + " Programming";

2. Using concat() Method
String s = "Java".concat(" Programming");

Output:
-------
Java Programming

----------------------------------------------------------
2. String Comparison
----------------------------------------------------------

Comparison means checking whether two
Strings are equal or not.

Methods:
--------

1. == Operator
   Compares References

2. equals()
   Compares Content

Example:

String a = "Java";
String b = "Java";

a == b

Output:
-------
true

----------------------------------------------------------
3. equalsIgnoreCase()
----------------------------------------------------------

Used to compare two Strings while
ignoring letter case.

Example:

"JAVA"
"java"

Output:
-------
true

----------------------------------------------------------
4. compareTo()
----------------------------------------------------------

Used to compare two Strings
lexicographically (dictionary order).

Rules:
------

Returns 0
If both Strings are equal.

Returns Negative Value
If first String is smaller.

Returns Positive Value
If first String is greater.

Example:

"Apple".compareTo("Banana")

Output:
-------
Negative Value

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Strings.
2. Perform Concatenation.
3. Compare Strings using ==.
4. Compare Strings using equals().
5. Compare Strings using equalsIgnoreCase().
6. Compare Strings using compareTo().
7. Display Results.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. User Authentication
2. Search Systems
3. Sorting Data
4. Form Validation
5. Text Processing

*/

public class str2 {

    public static void main(String[] args) {

        //------------- Concatenation ---------------------------
        
        // First Name
        String firstName = "Aditya";

        // Last Name
        String lastName = "Gupta";

        // Join Strings using +
        String fullName = firstName + " " + lastName;

        // Display Result
        System.out.println("Concatenation Using + :");
        System.out.println(fullName);

        // Create Strings
        String s1 = "Java";
        String s2 = " Programming";

        // Join Strings using concat()
        String result = s1.concat(s2);

        // Display Result
        System.out.println("\nConcatenation Using concat() :");
        System.out.println(result);



        //-------------------- String Comparison ---------------------------

        // SCP Objects
        String a = "Java";
        String b = "Java";

        // Heap Objects
        String x = new String("Hello");
        String y = new String("Hello");

        // Compare References
        System.out.println("\nUsing == Operator:");

        System.out.println("a == b : " + (a == b));
        System.out.println("x == y : " + (x == y));

        // Compare Content
        System.out.println("\nUsing equals() Method:");
        System.out.println("x.equals(y) : " + x.equals(y));



        // --------------- equalsIgnoreCase() ----------------------

        // Create Strings
        String str1 = "JAVA";
        String str2 = "java";

        // Ignore Case Comparison
        System.out.println("\nequalsIgnoreCase():");
        System.out.println(str1.equalsIgnoreCase(str2));


        
        //--------------- compareTo() -----------------------------

        // Create Strings
        String p = "Apple";
        String q = "Banana";

        // Lexicographical Comparison
        int compareResult = p.compareTo(q);

        // Display Result
        System.out.println("\ncompareTo():");
        System.out.println(compareResult);



        /*
        Output:

        Concatenation Using + :
        Aditya Gupta

        Concatenation Using concat() :
        Java Programming

        Using == Operator:
        a == b : true
        x == y : false

        Using equals() Method:
        x.equals(y) : true

        equalsIgnoreCase():
        true

        compareTo():
        -1

        */
    }
}