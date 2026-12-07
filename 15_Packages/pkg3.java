// ---------------- Built-in Packages in Java ----------------

/*

Definition:
-----------
Built-in Packages are the packages
already provided by Java.

These packages contain predefined
classes and interfaces that help
developers perform different tasks.

Java automatically provides thousands
of ready-made classes through built-in
packages.

----------------------------------------------------------
Common Built-in Packages:
----------------------------------------------------------

1. java.lang
2. java.util
3. java.io
4. java.sql
5. java.net

----------------------------------------------------------
1. java.lang Package:
----------------------------------------------------------

Automatically imported by Java.

Common Classes:
---------------
String
System
Math
Object

Example:
--------
String name = "Java";
Math.sqrt(25);

----------------------------------------------------------
2. java.util Package:
----------------------------------------------------------

Used for utility classes.

Common Classes:
---------------
Scanner
ArrayList
LinkedList
HashMap

Example:
--------
Scanner sc = new Scanner(System.in);

----------------------------------------------------------
3. java.io Package:
----------------------------------------------------------

Used for Input and Output operations.

Common Classes:
---------------
File
FileReader
FileWriter
BufferedReader

----------------------------------------------------------
4. java.sql Package:
----------------------------------------------------------

Used for Database Connectivity.

Common Interfaces:
------------------
Connection
Statement
ResultSet

----------------------------------------------------------
5. java.net Package:
----------------------------------------------------------

Used for Networking.

Common Classes:
---------------
URL
Socket
ServerSocket

----------------------------------------------------------
Syntax:
----------------------------------------------------------

import packageName.ClassName;

Example:

import java.util.Scanner;

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Import the required package.
2. Create object of package class.
3. Use its methods.
4. Perform required task.
5. Display output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Input Handling
2. Collection Framework
3. File Handling
4. Database Connectivity
5. Networking Applications

*/

import java.util.Scanner;

public class pkg3 {

    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Input Name
        System.out.print("Enter Your Name : ");
        String name = sc.nextLine();

        // Using java.lang Package Class
        int value = Math.abs(-50);

        // Print Name
        System.out.println("Name : " + name);

        // Print Absolute Value
        System.out.println("Absolute Value : " + value);

        /*
        Output:

        Enter Your Name : Aditya
        Name : Aditya
        Absolute Value : 50

        */
    }
}