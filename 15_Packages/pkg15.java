// ---------------- Default Package in Java ----------------

/*

Definition:
-----------
When a Java class is created without
a package statement, it automatically
belongs to the Default Package.

The Default Package is also known as
the Unnamed Package.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Without Package:

public class Demo {

}

No package statement is written.

----------------------------------------------------------
Example:
----------------------------------------------------------

public class Demo {

    public static void main(String[] args) {

        System.out.println("Default Package");
    }
}

----------------------------------------------------------
How Default Package Works?
----------------------------------------------------------

If we do not write:

package mypack;

then Java automatically places the class
inside the Default Package.

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. No Package Name
2. No Package Statement
3. Suitable for Small Programs
4. Automatically Created by Java
5. Not Recommended for Large Projects

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Easy for Beginners
2. No Package Setup Required
3. Simple Compilation
4. Useful for Small Programs

----------------------------------------------------------
Disadvantages:
----------------------------------------------------------

1. Poor Code Organization
2. Difficult to Manage Large Projects
3. Limited Reusability
4. Not Professional for Enterprise Applications

----------------------------------------------------------
Difference:
----------------------------------------------------------

Default Package
---------------
No package statement

Example:
--------
public class Demo {

}

----------------------------------------------------------

Named Package
-------------
Package statement required

Example:
--------
package mypack;

public class Demo {

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Java Class.
2. Do Not Write Package Statement.
3. Write Program Logic.
4. Compile Program.
5. Run Program.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Learning Java
2. Small Programs
3. Practice Programs
4. Classroom Examples
5. Quick Testing

*/

public class pkg15 {

    public static void main(String[] args) {

        // Print Message
        System.out.println("This class belongs to the Default Package.");

        /*
        Output:

        This class belongs to the Default Package.

        */
    }
}