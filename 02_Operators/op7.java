// ---------------- Bitwise Operators in Java ----------------

/*

Definition:
-----------
Bitwise Operators are used to perform operations on
individual bits of integer values.

Computers store data in binary form (0 and 1),
therefore bitwise operators work directly on bits.

Bitwise Operators:
------------------

&    Bitwise AND
|    Bitwise OR
^    Bitwise XOR
~    Bitwise NOT
<<   Left Shift
>>   Right Shift

Syntax:
-------
a & b
a | b
a ^ b
~a
a << n
a >> n

Example:
--------
a = 5  = 0101
b = 3  = 0011

*/

public class op7 {

    public static void main(String[] args) {

        int a = 5;
        int b = 3;

        System.out.println("Value of a = " + a);
        System.out.println("Binary of a = 0101");
        System.out.println();

        System.out.println("Value of b = " + b);
        System.out.println("Binary of b = 0011");
        System.out.println();


        // Bitwise AND (&)
        System.out.println("a & b = " + (a & b));

        /*
        
        0101
        0011
        ----
        0001 = 1
        
        */
        System.out.println();



        // Bitwise OR (|)
        System.out.println("a | b = " + (a | b));

        /*
        
        0101
        0011
        ----
        0111 = 7
        
        */
        System.out.println();



        // Bitwise XOR (^)
        System.out.println("a ^ b = " + (a ^ b));

        /*
        
        0101
        0011
        ----
        0110 = 6
        
        */
        System.out.println();



        // Bitwise NOT (~)
        System.out.println("~a = " + (~a));

        /*
        
        a = 5

        Binary:
        00000101

        After NOT:
        11111010

        Result = -6
        
        */
        System.out.println();



        // Left Shift (<<)
        System.out.println("a << 1 = " + (a << 1));

        /*
        
        0101 << 1
        1010 = 10
        
        */
        System.out.println("a << 2 = " + (a << 2));

        /*
        
        0101 << 2
        10100 = 20
        
        */
        System.out.println();



        // Right Shift (>>)
        System.out.println("a >> 1 = " + (a >> 1));

        /*
        
        0101 >> 1
        0010 = 2
        
        */
        System.out.println("a >> 2 = " + (a >> 2));

        /*
        
        0101 >> 2
        0001 = 1
        
        */
        System.out.println();

        

        // Complete Bit-by-Bit Representation

        System.out.println("Bitwise AND  Result = " + (a & b));
        System.out.println("Bitwise OR   Result = " + (a | b));
        System.out.println("Bitwise XOR  Result = " + (a ^ b));
        System.out.println("Bitwise NOT  Result = " + (~a));
        System.out.println("Left Shift   Result = " + (a << 1));
        System.out.println("Right Shift  Result = " + (a >> 1));
    }
}