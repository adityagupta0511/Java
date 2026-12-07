// ---------------- Autoboxing in Java ----------------

/*

Definition:
-----------
Autoboxing is the automatic conversion
of a Primitive Data Type into its
corresponding Wrapper Class Object.

Introduced:
-----------
Java 5

----------------------------------------------------------
Why Autoboxing?
----------------------------------------------------------

Before Java 5:

Programmers had to manually convert
Primitive Data Types into Wrapper Objects.

Example:

int number = 100;

Integer object =
        Integer.valueOf(number);

After Java 5:

JVM performs this conversion
automatically.

----------------------------------------------------------
Primitive → Wrapper
----------------------------------------------------------

byte    → Byte

short   → Short

int     → Integer

long    → Long

float   → Float

double  → Double

char    → Character

boolean → Boolean

----------------------------------------------------------
Syntax:
----------------------------------------------------------

int number = 100;

Integer object = number;

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Primitive Variable.
2. Assign Primitive Value
   to Wrapper Object.
3. JVM performs Autoboxing.
4. Display Result.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. ArrayList
2. HashMap
3. Collections Framework
4. Generics
5. Enterprise Applications

*/

public class oop64 {

    public static void main(String[] args) {

        // Primitive Variable
        int number = 100;

        // Autoboxing
        Integer object = number;

        // Display Result
        System.out.println("Primitive Value : " + number);

        System.out.println("Wrapper Object : " + object);

        /*
        Output:

        Primitive Value : 100

        Wrapper Object : 100

        */
    }
}