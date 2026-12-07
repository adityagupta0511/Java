// ---------------- Import Specific Class vs Import Package ----------------

/*

Definition:
-----------
Java allows us to import either:

1. A Specific Class
2. An Entire Package

Both methods are used to access classes
from another package.

----------------------------------------------------------
1. Import Specific Class
----------------------------------------------------------

When only one class is needed,
we import that particular class.

Syntax:
-------

import packageName.ClassName;

Example:
--------

import java.util.Scanner;

Benefits:
---------
1. Better Readability
2. Clear Code
3. Easy Maintenance
4. Preferred in Large Projects

----------------------------------------------------------
Example:
----------------------------------------------------------

import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
    }
}

----------------------------------------------------------
2. Import Entire Package
----------------------------------------------------------

When multiple classes from the same
package are needed, we can import
the entire package.

Syntax:
-------

import packageName.*;

Example:
--------

import java.util.*;

----------------------------------------------------------
Example:
----------------------------------------------------------

import java.util.*;

public class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> list =
        new ArrayList<>();
    }
}

----------------------------------------------------------
Difference:
----------------------------------------------------------

Import Specific Class
---------------------
import java.util.Scanner;

Imports:
---------
Only Scanner Class

----------------------------------------------------------

Import Entire Package
---------------------
import java.util.*;

Imports:
---------
All Classes of java.util Package

----------------------------------------------------------
Comparison Table:
----------------------------------------------------------

Feature                Specific Class      Entire Package
----------------------------------------------------------
Imported Classes       One Class           All Classes
Readability            High                Medium
Performance            Same               Same
Recommended            Yes                Depends
Large Projects         Preferred          Less Preferred

----------------------------------------------------------
Important Note:
----------------------------------------------------------

There is NO performance difference
between:

import java.util.Scanner;

and

import java.util.*;

Java imports classes only when they
are actually used.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Identify Required Classes.
2. Choose Import Type.
3. Import Class or Package.
4. Create Objects.
5. Use Methods.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Collection Framework
2. File Handling
3. Database Applications
4. Networking Programs
5. Enterprise Software

*/

import java.util.Scanner;

public class pkg13 {

    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Input Number
        System.out.print("Enter Number : ");
        int num = sc.nextInt();

        // Print Number
        System.out.println("Number = " + num);

        /*
        Output:

        Enter Number : 10
        Number = 10

        */
    }
}