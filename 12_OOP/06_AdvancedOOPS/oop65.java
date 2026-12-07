// ---------------- Unboxing in Java ----------------

/*

Definition:
-----------
Unboxing is the process of converting
a Wrapper Class Object into its
corresponding Primitive Data Type.

Introduced:
-----------
Java 5

----------------------------------------------------------
Why Unboxing?
----------------------------------------------------------

Collections store Wrapper Objects.

Sometimes we need Primitive Values
for calculations.

Unboxing converts Wrapper Objects
into Primitive Data Types.

----------------------------------------------------------
Wrapper → Primitive
----------------------------------------------------------

Byte      → byte

Short     → short

Integer   → int

Long      → long

Float     → float

Double    → double

Character → char

Boolean   → boolean

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Integer object = 100;

int number = object;

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Wrapper Object.
2. Assign Wrapper Object
   to Primitive Variable.
3. JVM performs Unboxing.
4. Display Result.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Mathematical Calculations
2. Collection Framework
3. Data Processing
4. Enterprise Applications
5. Java APIs

*/

public class oop65 {

    public static void main(String[] args) {

        // Wrapper Object
        Integer object = 100;

        // Unboxing
        int number = object;

        // Display Result
        System.out.println("Wrapper Object : " + object);

        System.out.println("Primitive Value : " + number);

        /*
        Output:

        Wrapper Object : 100

        Primitive Value : 100

        */
    }
}