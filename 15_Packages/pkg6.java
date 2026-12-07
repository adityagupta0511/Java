// ---------------- User-defined Package in Java ----------------

/*

Definition:
-----------
A Package created by the programmer
is called a User-defined Package.

User-defined Packages are used to organize
our own classes and interfaces.

They help in managing large projects
and avoiding naming conflicts.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

package packageName;

Example:

package mypack;

----------------------------------------------------------
How to Create a User-defined Package?
----------------------------------------------------------

Step 1:
-------
Create a Java File.

package mypack;

public class Message {

    public void show() {

        System.out.println("Welcome to Java");
    }
}

Step 2:
-------
Compile Program

javac -d . Message.java

Step 3:
-------
A folder named "mypack"
will be created automatically.

Step 4:
-------
Use this package in another program.

----------------------------------------------------------
Folder Structure:
----------------------------------------------------------

mypack
   |
   ---> Message.class

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Better Code Organization
2. Easy Maintenance
3. Reusability
4. Avoid Naming Conflicts
5. Better Project Structure

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Package.
2. Create a Class inside Package.
3. Compile using javac -d .
4. Import the Package.
5. Create Object.
6. Call Methods.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Software
2. Hospital Management System
3. Student Management System
4. Enterprise Applications
5. Large Java Projects

*/

package mypack;

public class pkg6 {

    // Method to Display Message
    public void show() {

        // Print Message
        System.out.println("This is a User-defined Package.");
    }
}

/*

Compilation Command:
--------------------

javac -d . F.java

Output Folder:
--------------

mypack
   |
   ---> F.class

*/