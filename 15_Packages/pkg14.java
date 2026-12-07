// ---------------- Fully Qualified Class Name in Java ----------------

/*

Definition:
-----------
A Fully Qualified Class Name (FQCN)
contains the complete package name
along with the class name.

It allows us to use a class directly
without using the import statement.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

packageName.ClassName objectName =
new packageName.ClassName();

----------------------------------------------------------
Example:
----------------------------------------------------------

java.util.Scanner sc =
new java.util.Scanner(System.in);

----------------------------------------------------------
Why Use Fully Qualified Class Name?
----------------------------------------------------------

1. No Need for Import Statement
2. Avoids Naming Conflicts
3. Clearly Identifies the Class
4. Useful When Two Packages Have
   Classes with Same Name

----------------------------------------------------------
Without Fully Qualified Class Name:
----------------------------------------------------------

import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {

        Scanner sc =
        new Scanner(System.in);
    }
}

----------------------------------------------------------
With Fully Qualified Class Name:
----------------------------------------------------------

public class Demo {

    public static void main(String[] args) {

        java.util.Scanner sc =
        new java.util.Scanner(System.in);
    }
}

----------------------------------------------------------
Naming Conflict Example:
----------------------------------------------------------

Suppose two packages contain
a class named Date.

java.util.Date

java.sql.Date

To avoid confusion:

java.util.Date date1 =
new java.util.Date();

java.sql.Date date2 =
new java.sql.Date(0);

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. No Import Required
2. Removes Ambiguity
3. Useful in Large Projects
4. Avoids Class Name Conflicts

----------------------------------------------------------
Disadvantages:
----------------------------------------------------------

1. Long Statements
2. Less Readable
3. Repeated Package Names

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Identify the Required Class.
2. Write Complete Package Name.
3. Create Object Using FQCN.
4. Call Methods.
5. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Enterprise Applications
2. Framework Development
3. Large Java Projects
4. Avoiding Naming Conflicts
5. Library Development

*/

public class pkg14 {

    public static void main(String[] args) {

        // Create Scanner Object using FQCN
        java.util.Scanner sc =
                new java.util.Scanner(System.in);

        // Input Number
        System.out.print("Enter Number : ");
        int num = sc.nextInt();

        // Print Number
        System.out.println("Number = " + num);

        /*
        Output:

        Enter Number : 25
        Number = 25

        */
    }
}