// ---------------- Reverse String in Java ----------------

/*

Definition:
-----------
Reversing a String means arranging its
characters in the opposite order.

Example:
--------

Original String : JAVA
Reversed String : AVAJ

Logic:
------

1. Start from the last character.
2. Move towards the first character.
3. Append each character to a new String.
4. Display the reversed String.

Methods Used:
-------------
1. length()
2. charAt()

Algorithm:
----------
1. Create a String.
2. Create an empty String.
3. Traverse String from last index to first.
4. Append each character to new String.
5. Display original and reversed String.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Palindrome Checking
2. Data Processing
3. Text Manipulation
4. String Algorithms
5. Interview Problems

*/

public class str5 {

    public static void main(String[] args) {

        // Original String
        String str = "JAVA";

        // Store Reversed String
        String reverse = "";


        //----------------- Reverse String -------------------
        
        // Traverse from Last to First
        for (int i = str.length() - 1; i >= 0; i--) {

            // Append Character
            reverse = reverse + str.charAt(i);
        }


        // Display Result

        System.out.println("Original String:");
        System.out.println(str);

        System.out.println("\nReversed String:");
        System.out.println(reverse);

        /*
        Output:

        Original String:
        JAVA

        Reversed String:
        AVAJ

        */

    }
}