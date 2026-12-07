// ---------------- Palindrome String in Java ----------------

/*

Definition:
-----------
A Palindrome String is a String that
remains the same even after reversing.

Examples:
---------

MADAM
NITIN
LEVEL
MALAYALAM

Logic:
------
1. Reverse the original String.
2. Compare original and reversed String.
3. If both are equal:
      Palindrome
   Otherwise:
      Not Palindrome

Methods Used:
-------------

1. length()
2. charAt()
3. equals()

Important:
----------
Always use equals() for String comparison.

Do NOT use ==

Algorithm:
----------

1. Create a String.
2. Reverse the String.
3. Compare original and reversed String.
4. Display result.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Text Processing
2. Data Validation
3. String Algorithms
4. Interview Problems
5. Pattern Matching

*/

public class str6 {

    public static void main(String[] args) {

        // Original String
        String str = "MADAM";

        // Store Reversed String
        String reverse = "";


        //-------------------- Reverse String ------------------

        // Traverse from Last to First
        for (int i = str.length() - 1; i >= 0; i--) {

            // Append Character
            reverse = reverse + str.charAt(i);
        }



        //---------------- Display Strings ------------------

        System.out.println("Original String:");
        System.out.println(str);

        System.out.println("\nReversed String:");
        System.out.println(reverse);


        //-------------- Check Palindrome -------------------------

        if (str.equals(reverse)) {
            System.out.println("\nPalindrome String");
        }
        else {
            System.out.println("\nNot a Palindrome String");
        }



        /*
        Output:

        Original String:
        MADAM

        Reversed String:
        MADAM

        Palindrome String

        */

    }
}