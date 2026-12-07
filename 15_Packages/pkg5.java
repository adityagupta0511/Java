// ---------------- Import Entire Package in Java ----------------

/*

Definition:
-----------
We can import all classes and interfaces
of a package using the * (asterisk) symbol.

This is called Import Entire Package.

Instead of importing classes one by one,
we can import the whole package at once.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

import packageName.*;

Example:

import java.util.*;

----------------------------------------------------------
How it Works?
----------------------------------------------------------

import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedList;

Can be written as:

import java.util.*;

----------------------------------------------------------
Important Note:
----------------------------------------------------------

Using * does not import sub-packages.

Example:

import java.util.*;

This imports classes inside java.util
but not packages inside java.util.

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Less Code
2. Easy to Write
3. Useful when many classes are used

----------------------------------------------------------
Disadvantages:
----------------------------------------------------------

1. Unclear which classes are being used
2. Not preferred in large projects

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import entire package using *.
2. Create objects of required classes.
3. Use their methods.
4. Perform operations.
5. Display output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Collection Framework
2. Utility Classes
3. Large Java Programs
4. Competitive Programming
5. Rapid Development

*/

import java.util.*;

public class pkg5 {

    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<String> list = new ArrayList<>();

        // Add Elements
        list.add("Java");
        list.add("Package");
        list.add("Import");

        // Print List
        System.out.println("ArrayList : " + list);

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Input Number
        System.out.print("Enter a Number : ");
        int num = sc.nextInt();

        // Print Number
        System.out.println("Entered Number : " + num);

        /*
        Output:

        ArrayList : [Java, Package, Import]

        Enter a Number : 25
        Entered Number : 25

        */
    }
}