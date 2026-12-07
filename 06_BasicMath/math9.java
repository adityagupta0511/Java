// ---------------- Vowel or Consonant in Java ----------------

/*

Definition:
-----------
This program checks whether a character is
a Vowel or a Consonant.

Vowels:
--------
A, E, I, O, U
a, e, i, o, u

Consonants:
-----------
All alphabets except vowels.

Examples:
----------
A  -> Vowel
e  -> Vowel
B  -> Consonant
z  -> Consonant

Logic:
------
1. Take a character input from the user.
2. Compare the character with all vowels.
3. If it matches any vowel,
   print "Vowel".
4. Otherwise,
   print "Consonant".

*/

import java.util.Scanner;

public class math9 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Character Input
        System.out.print("Enter a Character: ");
        char ch = sc.next().charAt(0);

        // Check Vowel Condition
        if (ch == 'A' || ch == 'E' || ch == 'I' ||
            ch == 'O' || ch == 'U' ||
            ch == 'a' || ch == 'e' || ch == 'i' ||
            ch == 'o' || ch == 'u') {

            System.out.println(ch + " is a Vowel");

        } else {
            System.out.println(ch + " is a Consonant");
        }

        // Close Scanner
        sc.close();
    }
}