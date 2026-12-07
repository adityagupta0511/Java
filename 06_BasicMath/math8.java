// ---------------- Take Character Input in Java ----------------

/*

Definition:
-----------
A character is a single letter, digit, or symbol.
In Java, the char data type is used to store a single character.

Examples:
---------
A
b
7
@
#

Data Type:
----------
char -> 2 bytes (16 bits)

Syntax:
-------
char variableName;

Example:
--------
char grade = 'A';
char symbol = '@';

Logic:
------
1. Create Scanner object.
2. Take input from user as a String.
3. Extract the first character using charAt(0).
4. Store it in a char variable.
5. Display the character.

*/

import java.util.Scanner;

public class math8 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Character Input
        System.out.print("Enter a Character: ");
        char ch = sc.next().charAt(0);

        // Display Entered Character
        System.out.println("Entered Character = " + ch);

        // Close Scanner
        sc.close();
    }
}