// ---------------- String Search Methods in Java ----------------

/*

Definition:
-----------
String Search Methods are used to search,
locate, and check specific characters
or sequences inside a String.

Topics Covered:
---------------
1. contains()
2. startsWith()
3. endsWith()
4. indexOf()
5. lastIndexOf()
6. isEmpty()

----------------------------------------------------------
1. contains()
----------------------------------------------------------

Used to check whether a String contains
a specified sequence of characters.

Syntax:
-------
stringName.contains("text");

Return Type:
------------
boolean

Example:
--------

String s = "Java Programming";
s.contains("Program");

Output:
-------
true

----------------------------------------------------------
2. startsWith()
----------------------------------------------------------

Used to check whether a String starts
with a specified prefix.

Syntax:
-------
stringName.startsWith("text");

Return Type:
------------
boolean

Example:
--------

String s = "Java Programming";
s.startsWith("Java");

Output:
-------
true

----------------------------------------------------------
3. endsWith()
----------------------------------------------------------

Used to check whether a String ends
with a specified suffix.

Syntax:
-------
stringName.endsWith("text");

Return Type:
------------
boolean

Example:
--------

String s = "Java Programming";
s.endsWith("ing");

Output:
-------
true

----------------------------------------------------------
4. indexOf()
----------------------------------------------------------

Used to find the first occurrence of
a character or substring.

Syntax:
-------
stringName.indexOf('a');
stringName.indexOf("text");

Return Type:
------------
int

Example:
--------

String s = "Programming";
s.indexOf('g');

Output:
-------
3

----------------------------------------------------------
5. lastIndexOf()
----------------------------------------------------------

Used to find the last occurrence of
a character or substring.

Syntax:
-------
stringName.lastIndexOf('a');

Return Type:
------------
int

Example:
--------
String s = "Programming";
s.lastIndexOf('g');

Output:
-------
10

----------------------------------------------------------
6. isEmpty()
----------------------------------------------------------

Used to check whether a String is empty.

Syntax:
-------
stringName.isEmpty();

Return Type:
------------
boolean

Example:
--------

String s = "";
s.isEmpty();

Output:
-------
true

----------------------------------------------------------
Algorithm:
----------------------------------------------------------
1. Create a String.
2. Check substring using contains().
3. Check prefix using startsWith().
4. Check suffix using endsWith().
5. Find first occurrence using indexOf().
6. Find last occurrence using lastIndexOf().
7. Check empty String using isEmpty().
8. Display results.

Time Complexity:
----------------
contains()      → O(n)
startsWith()    → O(n)
endsWith()      → O(n)
indexOf()       → O(n)
lastIndexOf()   → O(n)
isEmpty()       → O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Search Functionality
2. Input Validation
3. File Name Checking
4. URL Validation
5. Text Processing

*/

public class str3 {

    public static void main(String[] args) {

        // Create String
        String s = "Java Programming";

        
        //--------------- contains() ---------------------
        
        // Check Substring
        boolean containsResult =
                s.contains("Program");

        // Display Result
        System.out.println("contains(\"Program\") :");
        System.out.println(containsResult);


        //-------------- startsWith() -------------------
        
        // Check Prefix
        boolean startsResult =
                s.startsWith("Java");

        // Display Result
        System.out.println("\nstartsWith(\"Java\") :");
        System.out.println(startsResult);


        //------------------ endsWith() ---------------------
        
        // Check Suffix
        boolean endsResult =
                s.endsWith("ing");

        // Display Result
        System.out.println("\nendsWith(\"ing\") :");
        System.out.println(endsResult);


        // ---------------- indexOf() ---------------------------
        
        // Find First Occurrence
        int firstIndex =
                s.indexOf('g');

        // Display Result
        System.out.println("\nindexOf('g') :");
        System.out.println(firstIndex);



        //-------------- lastIndexOf() -----------------------
        
        // Find Last Occurrence
        int lastIndex =
                s.lastIndexOf('g');

        // Display Result
        System.out.println("\nlastIndexOf('g') :");
        System.out.println(lastIndex);



        //---------------- isEmpty() -----------------------

        // Empty String
        String empty = "";

        // Check Empty
        boolean emptyResult =
                empty.isEmpty();

        // Display Result
        System.out.println("\nisEmpty() :");
        System.out.println(emptyResult);



        /*
        Output:

        contains("Program") :
        true

        startsWith("Java") :
        true

        endsWith("ing") :
        true

        indexOf('g') :
        8

        lastIndexOf('g') :
        14

        isEmpty() :
        true

        */

    }
}