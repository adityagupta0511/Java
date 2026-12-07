// ---------------- NullPointerException ----------------

/*

Definition:
-----------
NullPointerException occurs when we try
to access a method, variable, or object
using a null reference.

It is one of the most common Runtime
Exceptions in Java.

A null reference means that the object
does not point to any memory location.

----------------------------------------------------------
What is Null?
----------------------------------------------------------

null is a special value in Java that
indicates the absence of an object.

Example:

String name = null;

Here, name does not refer to any object.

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
NullPointerException

----------------------------------------------------------
Common Causes:
----------------------------------------------------------

1. Calling a Method on null Object.
2. Accessing Object Variables using null.
3. Accessing Array using null Reference.
4. Returning null from a Method and
   using it without checking.

----------------------------------------------------------
Why Handle NullPointerException?
----------------------------------------------------------

1. Prevent Program Crash.
2. Improve Program Reliability.
3. Avoid Unexpected Errors.
4. Provide User-Friendly Messages.
5. Maintain Program Flow.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

try {

    // Code that may generate
    // NullPointerException

}

catch(NullPointerException exception) {

    // Handling Code

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Start the Program.
2. Create a null Reference.
3. Access a Method using null Reference.
4. NullPointerException Occurs.
5. Handle Exception using catch.
6. Continue Program Execution.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Web Applications
2. Banking Systems
3. Database Applications
4. Enterprise Software
5. Object-Oriented Programs

*/

public class ex11 {

    public static void main(String[] args) {

        // Start Message
        System.out.println("Program Started");

        try {

            // Null Reference
            String studentName = null;

            // Access Method Using null Reference
            int length = studentName.length();

            // Display Length
            System.out.println(
                    "Length : " + length);
        }

        // Handle NullPointerException
        catch (NullPointerException exception) {

            // Display Error Message
            System.out.println(
                    "Null Reference Found");
        }

        // Program Continues Normally
        System.out.println(
                "Program Ended Successfully");

        /*
        Output:

        Program Started

        Null Reference Found

        Program Ended Successfully

        */
    }
}