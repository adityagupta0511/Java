// ---------------- Import Statement in Java ----------------

/*

Definition:
-----------
The import statement is used to access
classes and interfaces from another package.

Without import, we cannot directly use
classes from other packages.

The import statement is written after
the package statement and before the class.

----------------------------------------------------------
Why Import is Needed?
----------------------------------------------------------

Many useful classes are stored inside
different packages.

Examples:
---------
Scanner   -> java.util package
ArrayList -> java.util package
File      -> java.io package

To use these classes easily,
we import them.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

import packageName.ClassName;

Example:

import java.util.Scanner;

----------------------------------------------------------
How it Works?
----------------------------------------------------------

Without Import:

java.util.Scanner sc =
new java.util.Scanner(System.in);

With Import:

Scanner sc =
new Scanner(System.in);

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import the required class.
2. Create an object of the class.
3. Use its methods.
4. Perform the desired operation.
5. Display the result.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Taking User Input
2. Collection Framework
3. File Handling
4. Database Connectivity
5. Networking Applications

*/

import java.util.Scanner;

public class pkg4 {

    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Input Number
        System.out.print("Enter a Number : ");
        int num = sc.nextInt();

        // Print Number
        System.out.println("Entered Number : " + num);

        /*
        Output:

        Enter a Number : 10
        Entered Number : 10

        */
    }
}