// ---------------- Common Errors in Packages in Java ----------------

/*

Definition:
-----------
While working with Packages in Java,
beginners often make mistakes related
to package declaration, folder structure,
import statements, and compilation.

Understanding these common errors helps
in debugging package-related problems.

----------------------------------------------------------
Error 1 : Package Statement Not First
----------------------------------------------------------

Incorrect:

import java.util.Scanner;

package mypack;

public class Demo {

}

Error:
------
Package statement must be the first
statement in the source file.

Correct:

package mypack;

import java.util.Scanner;

public class Demo {

}

----------------------------------------------------------
Error 2 : Wrong Folder Structure
----------------------------------------------------------

Package:

package mypack;

Expected Folder:

mypack/

If the package name and folder structure
do not match, Java cannot locate the class.

----------------------------------------------------------
Error 3 : Class Not Found
----------------------------------------------------------

Example:

java mypack.Demo

Error:

Error:
Could not find or load main class
mypack.Demo

Reason:
-------
1. Wrong package name
2. Wrong class name
3. Incorrect compilation

----------------------------------------------------------
Error 4 : Incorrect Import Statement
----------------------------------------------------------

Incorrect:

import java.util.Scaner;

Error:
------
Class does not exist.

Correct:

import java.util.Scanner;

----------------------------------------------------------
Error 5 : Package Does Not Exist
----------------------------------------------------------

Example:

import mypack.Student;

Error:

package mypack does not exist

Reason:
-------
1. Package not compiled
2. Wrong package name
3. Wrong folder location

----------------------------------------------------------
Error 6 : Missing Compilation Option
----------------------------------------------------------

Incorrect:

javac Demo.java

Correct:

javac -d . Demo.java

Without -d option, package folders
may not be created properly.

----------------------------------------------------------
Error 7 : Multiple Package Statements
----------------------------------------------------------

Incorrect:

package student;

package college;

public class Demo {

}

Error:
------
Only one package statement is allowed
in a Java source file.

----------------------------------------------------------
Error 8 : Using Uppercase Package Names
----------------------------------------------------------

Incorrect:

package MyPack;

Correct:

package mypack;

Package names should generally
be written in lowercase.

----------------------------------------------------------
Error 9 : Importing Wrong Class
----------------------------------------------------------

Example:

import java.util.Arraylist;

Error:
------
Class name is case-sensitive.

Correct:

import java.util.ArrayList;

----------------------------------------------------------
Error 10 : Forgetting Fully Qualified Name
----------------------------------------------------------

Running:

java Demo

Instead of:

java mypack.Demo

This causes runtime errors when
the class belongs to a package.

----------------------------------------------------------
Tips to Avoid Errors:
----------------------------------------------------------

1. Keep Package Statement First.
2. Use Lowercase Package Names.
3. Follow Correct Folder Structure.
4. Use Correct Import Statements.
5. Compile Using javac -d .
6. Run Using packageName.ClassName.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Package Correctly.
2. Verify Folder Structure.
3. Check Import Statements.
4. Compile Program Properly.
5. Run Using Full Package Name.
6. Fix Errors if Found.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Debugging Java Programs
2. Package Management
3. Enterprise Applications
4. Software Development
5. Interview Preparation

*/

public class pkg20 {

    public static void main(String[] args) {

        // Print Message
        System.out.println("Learn Package Errors to Avoid Debugging Issues.");

        /*
        Output:

        Learn Package Errors to Avoid Debugging Issues.

        */
    }
}