// ---------------- Implicit Type Casting (Automatic Type Casting) ----------------

/*

Definition:
-----------
Type Casting means converting one data type into another.

Implicit Type Casting:
----------------------
When Java automatically converts a smaller data type
into a larger compatible data type, it is called
Implicit Type Casting or Widening Conversion.

Conversion Hierarchy:
---------------------

byte
  ↓
short
  ↓
int
  ↓
long
  ↓
float
  ↓
double

Examples:
---------
int    → long
long   → float
float  → double

Syntax:
-------
largerDataType variable = smallerDataTypeVariable;

Example:
--------
int num = 100;
long value = num;

*/

public class basic8 {

    public static void main(String[] args) {

        // Integer Variable
        int i = 100;

        // int → long (Automatic Conversion)
        long l = i;

        // long → float (Automatic Conversion)
        float f = l;

        // float → double (Automatic Conversion)
        double d = f;

        // Print Original Integer Value
        System.out.println(i);

        // Print Long Value
        System.out.println(l);

        // Print Float Value
        System.out.println(f);

        // Print Double Value
        System.out.println(d);
    }
}