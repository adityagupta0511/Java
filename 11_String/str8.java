// ---------------- Count Words in String ----------------

/*

Definition:
-----------
A Word is a group of characters separated
by one or more spaces.

This program counts the total number
of words present in a String.

Example:
--------

Input:
Java Programming Language

Output:
3

Words:
------
Java
Programming
Language

Logic:
-----
1. Remove extra spaces from both ends.
2. Split the String using space as delimiter.
3. Store words in an array.
4. Count array elements.
5. Display total words.

Methods Used:
-------------
1. trim()
2. split()
3. length

Algorithm:
----------
1. Create a String.
2. Remove leading and trailing spaces.
3. Split String into words.
4. Count total words.
5. Display result.

Time Complexity:
----------------
O(n)

Space Complexity:
----------------
O(n)

Applications:
-------------
1. Text Processing
2. Document Analysis
3. Search Engines
4. Language Processing
5. Interview Problems

*/

public class str8 {

    public static void main(String[] args) {

        // Original String
        String str = "Java Programming Language";


        //------------- Remove Extra Space ----------------

        // Trim String
        str = str.trim();


        //----------------- Split String into Words ----------------

        // Store Words
        String[] words = str.split(" ");


        //------------------ Count Words -------------------------
    
        // Total Words
        int count = words.length;


        //------------------- Display Words ----------------------

        System.out.println("Words:");

        // Traverse Array
        for (String word : words) {

            // Display Word
            System.out.println(word);
        }


        // -------------- Display Result ------------------------
    
        System.out.println("\nTotal Words:");
        System.out.println(count);

        /*
        Output:

        Words:
        Java
        Programming
        Language

        Total Words:
        3

        */

    }
}