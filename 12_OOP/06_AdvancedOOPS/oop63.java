// ---------------- Wrapper Class in Java ----------------

/*

Definition:
-----------
Wrapper Classes are used to convert
Primitive Data Types into Objects.

Java provides Wrapper Classes for
all Primitive Data Types.

----------------------------------------------------------
Why Wrapper Class?
----------------------------------------------------------

Collections store Objects only.

Primitive Data Types cannot be stored
directly in Collections.

Therefore Wrapper Classes are used.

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
Advantages:
----------------------------------------------------------

1. Object Representation
2. Collection Framework Support
3. Utility Methods
4. Parsing Operations
5. Autoboxing Support

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Primitive Variable.
2. Convert into Wrapper Object.
3. Convert Wrapper into Primitive.
4. Display Output.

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
4. Data Conversion
5. Enterprise Applications

*/

public class oop63 {

    public static void main(String[] args) {

        // Primitive Data Type
        int number = 100;



        // Boxing
        Integer integerObject =
                Integer.valueOf(number);

        System.out.println(
                "Wrapper Object : "
                + integerObject
        );



        // Unboxing
        int value = integerObject.intValue();

        System.out.println(
                "Primitive Value : "
                + value
        );



        /*
        Output:

        Wrapper Object : 100

        Primitive Value : 100

        */
    }
}