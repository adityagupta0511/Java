// ---------------- ASCII Value of Characters in Java ----------------

/*

Definition:
-----------
ASCII stands for:
American Standard Code for Information Interchange
ASCII is a character encoding system used to represent characters as numbers.
Every character has a unique ASCII value.

Examples:
---------
A = 65
B = 66
C = 67

a = 97
b = 98
c = 99

0 = 48
1 = 49
2 = 50

@ = 64
# = 35

Data Type:
----------
char stores a character.

When a char is converted into an int,
Java automatically gives its ASCII value.

Syntax:
-------
int ascii = (int) character;

*/

import java.util.Scanner;

public class math10 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Character Input
        System.out.print("Enter a Character: ");
        char ch = sc.next().charAt(0);

        // Convert Character into ASCII Value
        int ascii = (int) ch;

        // Display Result
        System.out.println("Character = " + ch);
        System.out.println("ASCII Value = " + ascii);

        // Close Scanner
        sc.close();
    }
}