// ---------------- Using User-defined Package in Java ----------------

/*

Definition:
-----------
Classes created inside a User-defined Package
can be imported and used in another program.

The import keyword is used to access
classes from the package.

----------------------------------------------------------
Previously Created Package:
----------------------------------------------------------

package mypack;

public class F {

    public void show() {

        System.out.println("This is a User-defined Package.");
    }
}

----------------------------------------------------------
Syntax:
----------------------------------------------------------

import packageName.ClassName;

Example:

import mypack.F;

----------------------------------------------------------
Steps to Use User-defined Package:
----------------------------------------------------------

1. Create Package Class.
2. Compile Package Class.
3. Import Package Class.
4. Create Object.
5. Call Methods.
6. Display Output.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import the package class.
2. Create an object.
3. Call the required method.
4. Execute the program.
5. Display output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Code Reusability
2. Large Projects
3. Enterprise Applications
4. Banking Systems
5. Software Development

*/

import mypack.pkg6;

public class pkg7 {

    public static void main(String[] args) {

        // Create Object of Package Class
        pkg6 obj = new pkg6();

        // Call Method
        obj.show();

        /*
        Output:

        This is a User-defined Package.

        */
    }
}

/*

Compilation:
------------

javac -d . F.java
javac G.java

Run:
----

java G

*/