// ---------------- Main Method Explained ----------------

/*

Definition:
-----------
The main() method is the entry point of
every Java application.

When a Java program starts, the JVM
(Java Virtual Machine) first looks for
the main() method.

Program execution begins from the main()
method and ends when the main() method
finishes execution.

Syntax:
--------

public static void main(String[] args) {

    // statements
}

Explanation of Each Part:
-------------------------

1. public
---------
public is an access modifier.

It makes the main() method accessible
from anywhere.

The JVM must be able to access the
main() method to start the program.

2. static
---------
static means the method belongs to
the class rather than an object.

Because of static, the JVM can call
main() without creating an object
of the class.

3. void
-------
void means the method does not return
any value.

The JVM does not expect any value
from the main() method.

4. main
-------
main is the name of the method.

The JVM specifically searches for a
method named main().

If the method name is changed, the
program will not start automatically.

5. String[] args
----------------
String[] args is used to receive
Command Line Arguments.

args is an array of String values.

Example:

java P Aditya Gupta
args[0] = "Aditya"
args[1] = "Gupta"

Visual Representation:
----------------------

JVM
 |
 |
 └── main()
        |
        |
        └── Program Execution Starts

Execution Flow:
---------------

JVM
 |
 |
 └── main()
        |
        ├── Statement 1
        |
        ├── Statement 2
        |
        └── Statement 3

Program Ends

Important Points:
-----------------

1. Every standalone Java application
   requires a main() method.

2. Program execution always starts
   from main().

3. main() can call other methods.

4. Only one main() method is used as
   the starting point of execution.

5. The parameter name args can be
   changed.

Example:

public static void main(String[] data)

This is also valid.

Common Variations:
------------------
Valid:

public static void main(String[] args)
public static void main(String args[])
public static void main(String[] data)

Invalid:

public void main(String[] args)
static void main(String[] args)
void main(String[] args)

Reason:
-------
The JVM requires the exact signature:
public static void main(String[] args)

Algorithm:
----------
1. JVM loads the class.
2. JVM searches for main().
3. Execution starts from main().
4. Statements execute one by one.
5. Program terminates after execution.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Starting Java Applications
2. Console Programs
3. Desktop Applications
4. Enterprise Applications
5. Software Development

*/

public class func15 {

    public static void main(String[] args) {

        // Display Message
        System.out.println("Program Execution Starts Here");

        /*
        Output:

        Program Execution Starts Here
        */
    }
}