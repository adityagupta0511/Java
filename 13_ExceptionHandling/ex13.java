// ---------------- NumberFormatException ----------------

/*

Definition:
-----------
NumberFormatException occurs when we try
to convert an invalid String into a
numeric value.

It is a Runtime Exception and is generated
automatically by JVM.

This Exception usually occurs when the
String contains alphabets, special
characters, or an invalid number format.

----------------------------------------------------------
What is Type Conversion?
----------------------------------------------------------

Type Conversion means converting one
data type into another data type.

Example:

String str = "100";

int number = Integer.parseInt(str);

Output:

100

----------------------------------------------------------
When Does It Occur?
----------------------------------------------------------

If the String does not contain a
valid numeric value.

Examples:

"ABC"
"10A"
"12.5"  (for Integer)
"@123"

----------------------------------------------------------
Exception Hierarchy:
----------------------------------------------------------

Object
   |
Throwable
   |
Exception
   |
RuntimeException
   |
IllegalArgumentException
   |
NumberFormatException

----------------------------------------------------------
Why Handle NumberFormatException?
----------------------------------------------------------

1. Prevent Program Crash.
2. Validate User Input.
3. Improve Program Reliability.
4. Maintain Program Flow.
5. Avoid Invalid Data Processing.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    // String to Number Conversion

}

catch(NumberFormatException exception) {

    // Handling Code

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Create a String.
3. Convert String into Integer.
4. Invalid Conversion Occurs.
5. NumberFormatException Generated.
6. Handle Exception using catch.
7. Continue Program Execution.
8. Display Output.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Form Validation
2. Banking Applications
3. Calculator Programs
4. Data Processing Systems
5. User Input Validation

*/

public class ex13 {

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        try {

            // Invalid Numeric String
            String value = "ABC";

            // Convert String to Integer
            int number =
                    Integer.parseInt(value);

            // Display Number
            System.out.println(
                    "Number : " + number);
        }

        // Handle NumberFormatException
        catch (NumberFormatException exception) {

            // Display Error Message
            System.out.println(
                    "Invalid Number Format");
        }

        // Program Continues Normally
        System.out.println(
                "Program Ended Successfully");

        /*
        Output:

        Program Started

        Invalid Number Format

        Program Ended Successfully

        */
    }
}