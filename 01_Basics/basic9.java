// ---------------- Explicit Type Casting (Manual Type Casting) ----------------

/*

Definition:
-----------
Type Casting means converting one data type
into another data type.

Explicit Type Casting:
----------------------
When a programmer manually converts a larger
data type into a smaller data type using the
cast operator, it is called Explicit Type Casting.

Other Names:
------------
1. Manual Type Casting
2. Narrowing Conversion

Why Required?
-------------
Java does not perform this conversion automatically
because data loss may occur.

Characteristics:
----------------
✓ Performed Manually
✓ Cast Operator Required
✓ Data Loss Possible
✓ Less Safe than Implicit Casting

Cast Operator:
--------------
(dataType)

Syntax:
-------
smallerDataType variable = (smallerDataType) largerDataTypeVariable;

Examples:
---------
double → int
long   → byte
float  → int

Conversion Hierarchy:
---------------------

double
  ↓
float
  ↓
long
  ↓
int
  ↓
short
  ↓
byte

Program Objective:
------------------
To demonstrate Explicit Type Casting and possible data loss.

*/

public class basic9 {

    public static void main(String args[]) {

        // double to int
        double d = 9.99;
        int i = (int) d;

        System.out.println(i);

        // long to byte
        long l = 1000L;
        byte b = (byte) l;

        System.out.println(b);

        // float to int
        float f = 3.99f;
        int x = (int) f;

        System.out.println(x);
    }
}