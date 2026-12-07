// ---------------- Anagram String in Java ----------------

/*

Definition:
-----------
Two Strings are called Anagrams if they
contain the same characters with the
same frequency, but the characters may
be arranged in a different order.

Examples:
---------

listen  -> silent
heart   -> earth
race    -> care

Example:

listen
↓
Sort Characters
↓
eilnst


silent
↓
Sort Characters
↓
eilnst

Both are equal

Therefore:
Anagram String

Logic:
------
1. Convert both Strings into character arrays.
2. Sort both arrays.
3. Compare sorted arrays.
4. If both arrays are equal:
      Anagram
   Otherwise:
      Not Anagram

Methods Used:
-------------
1. toCharArray()
2. Arrays.sort()
3. Arrays.equals()

Algorithm:
----------
1. Create two Strings.
2. Convert Strings into character arrays.
3. Sort both arrays.
4. Compare arrays.
5. Display result.

Time Complexity:
----------------
O(n log n)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Text Processing
2. Spell Checking
3. Search Systems
4. String Algorithms
5. Interview Problems

*/

import java.util.Arrays;

public class str9 {

    public static void main(String[] args) {

        // First String
        String str1 = "listen";

        // Second String
        String str2 = "silent";


        //--------- Convert to Character Array -----------------
    
        // Character Array of First String
        char[] arr1 = str1.toCharArray();

        // Character Array of Second String
        char[] arr2 = str2.toCharArray();


        //----------- Sort Arrays -------------------------

        // Sort First Array
        Arrays.sort(arr1);

        // Sort Second Array
        Arrays.sort(arr2);


        //------------------- Compare Arrays ------------------
    
        // Check Anagram
        boolean result = Arrays.equals(arr1, arr2);


        //----------------- Display Strings --------------------
        

        System.out.println("First String:");
        System.out.println(str1);

        System.out.println("\nSecond String:");
        System.out.println(str2);


        
        //----------------- Display Result -----------------------

        if (result) {
            System.out.println("\nAnagram String");
        }
        else {
            System.out.println("\nNot an Anagram String");
        }



        /*
        Output:

        First String:
        listen

        Second String:
        silent

        Anagram String

        */

    }
}