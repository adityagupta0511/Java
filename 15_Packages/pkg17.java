// ---------------- Compile and Run Package Program in Java ----------------

/*

Definition:
-----------
When a class belongs to a package,
it must be compiled and executed
using package-related commands.

The Java compiler creates the required
package folders automatically.

----------------------------------------------------------
Step 1 : Create Package Class
----------------------------------------------------------

File Name:
----------
Demo.java

Code:
-----

package mypack;

public class Demo {

    public void show() {

        System.out.println("Welcome to Java Packages");
    }
}

----------------------------------------------------------
Step 2 : Compile Package Program
----------------------------------------------------------

Syntax:
-------

javac -d . FileName.java

Example:
--------

javac -d . Demo.java

----------------------------------------------------------
Meaning of -d
----------------------------------------------------------

-d stands for Directory.

It tells the compiler where to create
the package folder structure.

Example:

javac -d . Demo.java

Here:

. (dot) means Current Directory.

----------------------------------------------------------
After Compilation
----------------------------------------------------------

Folder Structure:

Project Folder
|
|-- Demo.java
|
|-- mypack
     |
     |-- Demo.class

The package folder is created
automatically by Java.

----------------------------------------------------------
Step 3 : Run Package Program
----------------------------------------------------------

Syntax:
-------

java packageName.ClassName

Example:
--------

java mypack.Demo

----------------------------------------------------------
Important Rules:
----------------------------------------------------------

1. Package name and folder name
   should be the same.

2. Use javac -d . while compiling.

3. Run program using the
   fully qualified class name.

4. Package statement must be
   the first line of the file.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Package.
2. Create Class inside Package.
3. Compile using javac -d .
4. Package Folder is Created.
5. Run using packageName.ClassName.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Enterprise Applications
2. Banking Systems
3. Large Java Projects
4. Android Development
5. Software Development

*/

package mypack;

public class pkg17 {

    // Method to Display Message
    public void show() {

        // Print Message
        System.out.println("Package Program Executed Successfully");
    }
}

/*

Compilation Command:
--------------------

javac -d . Q.java

Run Command:
------------

java mypack.Q

Output:
-------

Package Program Executed Successfully

*/