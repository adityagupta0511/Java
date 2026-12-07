// ---------------- Package Statement Rules in Java ----------------

/*

Definition:
-----------
The package statement is used to declare
that a class belongs to a particular package.

It helps Java organize classes properly.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

package packageName;

Example:

package mypack;

public class Demo {

}

----------------------------------------------------------
Important Rules:
----------------------------------------------------------

Rule 1:
-------
Package statement must be the first
statement in the Java file.

Correct:

package mypack;
import java.util.Scanner;

public class Demo {

}

Incorrect:

import java.util.Scanner;
package mypack;

----------------------------------------------------------
Rule 2:
-------
Only one package statement is allowed
in a Java source file.

Correct:

package mypack;

Incorrect:

package mypack;
package student;

----------------------------------------------------------
Rule 3:
-------
Package name should be written
in lowercase letters.

Correct:

package mypack;

Incorrect:

package MyPack;

----------------------------------------------------------
Rule 4:
-------
Package name and folder name
should be the same.

Example:

package mypack;

Folder:
-------
mypack

----------------------------------------------------------
Rule 5:
-------
Package statement must be written
before import statements.

Correct:

package mypack;

import java.util.Scanner;

----------------------------------------------------------
Rule 6:
-------
A class without a package statement
belongs to the Default Package.

Example:

public class Demo {

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Package Name.
2. Write Package Statement.
3. Place it at the top of file.
4. Write Import Statements.
5. Create Class.
6. Compile Program.
7. Execute Program.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Organizing Java Programs
2. Enterprise Applications
3. Large Projects
4. Code Maintenance
5. Software Development

*/

public class pkg8 {

    public static void main(String[] args) {

        // Print Rules Message
        System.out.println("Package Statement Rules in Java");

        /*
        Output:

        Package Statement Rules in Java

        */
    }
}