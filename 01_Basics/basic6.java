// ---------------- Local, Static and Instance Variables ----------------

/*

Definition:
-----------
Variables in Java are classified based on where 
they are declared and how they are used.

Types of Variables:
-------------------
1. Local Variable
2. Instance Variable
3. Static Variable

---------------------------------------------------------

Local Variable:
---------------
A variable declared inside a method, constructor, or block.

Memory Area:
------------
Stack Memory

Syntax:
-------
dataType variableName = value;

Example:
--------
int marks = 95;

---------------------------------------------------------

Instance Variable:
------------------
A variable declared inside a class but
outside all methods, constructors, and blocks.

Memory Area:
------------
Heap Memory

Syntax:
-------
dataType variableName = value;

Example:
--------
int studentAge = 20;

---------------------------------------------------------

Static Variable:
----------------
A variable declared using the static keyword.

Memory Area:
------------
Method Area

Syntax:
-------
static dataType variableName = value;

Example:
--------
static int collegeCode = 101;


*/

public class basic6 {

    // Static Variable
    static int collegeCode = 101;

    // Instance Variable
    int studentAge = 20;

    public static void main(String[] args) {

        // Local Variable
        int marks = 95;

        // Create Object
        basic6 ref = new basic6();

        // Print Local Variable
        System.out.println("Local Variable    : " + marks);

        // Print Static Variable
        System.out.println("Static Variable   : " + basic6.collegeCode);

        // Print Instance Variable
        System.out.println("Instance Variable : " + ref.studentAge);
    }
}