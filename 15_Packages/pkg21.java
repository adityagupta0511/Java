// ---------------- Complete Package Example in Java ----------------

/*

Definition:
-----------
A Complete Package Example demonstrates
how to create a package, compile it,
import it, and use its classes in
another Java program.

----------------------------------------------------------
Step 1 : Create Package Class
----------------------------------------------------------

File Name:
----------
Add.java

Code:
-----

package calculator;

public class Add {

    // Method to Add Two Numbers
    public int sum(int a, int b) {

        return a + b;
    }
}

----------------------------------------------------------
Step 2 : Compile Package Class
----------------------------------------------------------

Command:
--------

javac -d . Add.java

Folder Structure Created:
-------------------------

calculator
    |
    ---> Add.class

----------------------------------------------------------
Step 3 : Create Main Class
----------------------------------------------------------

File Name:
----------
U.java

Code:
-----

import calculator.Add;

public class U {

    public static void main(String[] args) {

        Add obj = new Add();

        int result = obj.sum(10, 20);

        System.out.println(result);
    }
}

----------------------------------------------------------
Step 4 : Compile Main Class
----------------------------------------------------------

Command:
--------

javac U.java

----------------------------------------------------------
Step 5 : Run Program
----------------------------------------------------------

Command:
--------

java U

----------------------------------------------------------
Program Flow:
----------------------------------------------------------

1. Create Package calculator.
2. Create Add Class inside Package.
3. Compile Package Class.
4. Import Add Class.
5. Create Object.
6. Call sum() Method.
7. Display Result.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Package.
2. Create Class inside Package.
3. Compile using javac -d .
4. Import Package Class.
5. Create Object.
6. Call Method.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Applications
2. Student Management Systems
3. Enterprise Software
4. Utility Libraries
5. Large Java Projects

*/

// Import Package Class
import calculator.Add;

public class pkg21 {

    public static void main(String[] args) {

        // Create Object
        Add obj = new Add();

        // Call Method
        int result = obj.sum(10, 20);

        // Print Result
        System.out.println("Sum = " + result);

        /*
        Output:

        Sum = 30

        */
    }
}

/*

---------------- Package Class ----------------

package calculator;

public class Add {

    // Method to Add Two Numbers
    public int sum(int a, int b) {

        return a + b;
    }
}

---------------- Compilation Commands ----------------

javac -d . Add.java

javac U.java

java U

*/