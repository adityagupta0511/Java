// ---------------- Count Vowels in String ----------------

/*

Definition:
-----------
A Vowel is a character that belongs to:
A, E, I, O, U
         or
a, e, i, o, u

This program counts the total number
of vowels present in a String.

Example:
--------

Input:
Java Programming

Output:
5

Vowels:
--------
a
a
o
a
i

Logic:
------
1. Traverse each character of the String.
2. Convert character into lowercase.
3. Check whether character is:
      a, e, i, o, u
4. If true, increase count.
5. Display total vowels.

Methods Used:
-------------
1. length()
2. charAt()
3. Character.toLowerCase()

Algorithm:
----------
1. Create a String.
2. Initialize vowel count as 0.
3. Traverse String using loop.
4. Convert character to lowercase.
5. Check vowel condition.
6. Increment count.
7. Display total vowels.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Text Processing
2. Data Analysis
3. Language Processing
4. String Algorithms
5. Interview Problems

*/

public class str7 {

    public static void main(String[] args) {

        // Original String
        String str = "Java Programming";

        // Store Vowel Count
        int count = 0;


        //----------------------- Count Vowels -----------------------
    
        // Traverse String
        for (int i = 0; i < str.length(); i++) {

            // Current Character
            char ch =
                    Character.toLowerCase(str.charAt(i));

            // Check Vowel
            if (ch == 'a' ||
                ch == 'e' ||
                ch == 'i' ||
                ch == 'o' ||
                ch == 'u') {

                // Increase Count
                count++;
            }
        }



        //------------------ Display Result ----------------------
    
        System.out.println("String:");
        System.out.println(str);

        System.out.println("\nTotal Vowels:");
        System.out.println(count);



        /*
        Output:

        String:
        Java Programming

        Total Vowels:
        5

        */

    }
}