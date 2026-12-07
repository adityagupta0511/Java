// ---------------- Uppercase and Lowercase Conversion in Java ----------------

/*

Definition:
-----------
This program converts:
Uppercase Letter → Lowercase Letter
             and
Lowercase Letter → Uppercase Letter

Uppercase Letters:
------------------
A to Z ASCII Range:
65 to 90

Lowercase Letters:
------------------
a to z ASCII Range:
97 to 122

ASCII Difference:
-----------------
'A' = 65
'a' = 97

Difference = 32

Therefore:
Uppercase → Lowercase
Character + 32

Lowercase → Uppercase
Character - 32

Examples:
----------
A → a
B → b
a → A
z → Z

Logic:
------
1. Take a character input.
2. Check whether it is uppercase.
3. If uppercase, add 32.
4. Check whether it is lowercase.
5. If lowercase, subtract 32.
6. Display the converted character.

*/

import java.util.Scanner;

public class math28 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Character Input
        System.out.print("Enter a Character: ");
        char ch = sc.next().charAt(0);

        // Check Uppercase Alphabet
        if (ch >= 'A' && ch <= 'Z') {
            char lowerCase = (char) (ch + 32);
            System.out.println("Original Character  = " + ch);
            System.out.println("Lowercase Character = " + lowerCase);
        }

        // Check Lowercase Alphabet
        else if (ch >= 'a' && ch <= 'z') {
            char upperCase = (char) (ch - 32);
            System.out.println("Original Character  = " + ch);
            System.out.println("Uppercase Character = " + upperCase);
        }

        // Invalid Character
        else {
            System.out.println("Invalid Alphabet Entered.");
        }

        // Close Scanner
        sc.close();
    }
}