// ---------------- Print Alphabets from A to Z in Java ----------------

/*

Definition:
-----------
This program prints all capital alphabets from A to Z.

Alphabets:
----------
A B C D E F G H I J K L M
N O P Q R S T U V W X Y Z

Logic:
------
Every character has an ASCII value.
A = 65
B = 66
C = 67
...
Z = 90

We can use a loop starting from 'A' and continue until 'Z'.

Since characters are stored internally as numbers, Java automatically
moves to the next character when we increment.

*/

public class math11 {

    public static void main(String[] args) {

        // Display Heading
        System.out.println("Alphabets from A to Z:");

        // Print Alphabets
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            System.out.print(ch + " ");
        }
    }
}