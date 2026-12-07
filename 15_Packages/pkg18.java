// ---------------- Package vs Folder in Java ----------------

/*

Definition:
-----------
Package and Folder are related concepts,
but they are not the same.

A Package is a Java concept used to
organize classes logically.

A Folder is an Operating System concept
used to organize files physically.

----------------------------------------------------------
Package:
----------------------------------------------------------

A Package is a logical grouping of
related classes, interfaces, and
sub-packages.

Example:

package banking;

Classes:

Account
Customer
Transaction

----------------------------------------------------------
Folder:
----------------------------------------------------------

A Folder is a physical directory
on the computer that stores files.

Example:

banking
   |
   ---> Account.java
   ---> Customer.java
   ---> Transaction.java

----------------------------------------------------------
Relationship:
----------------------------------------------------------

Usually, Java Package names map
to Folder names.

Example:

package banking;

Folder:

banking/

----------------------------------------------------------
Example:
----------------------------------------------------------

Package Name:

package college.student;

Folder Structure:

college
   |
   ---> student
           |
           ---> Student.java

----------------------------------------------------------
Difference Between Package and Folder:
----------------------------------------------------------

Package
-------
1. Java Concept
2. Logical Grouping
3. Organizes Classes
4. Used in Source Code
5. Defined using package keyword

----------------------------------------------------------

Folder
------
1. Operating System Concept
2. Physical Directory
3. Stores Files
4. Exists on Disk
5. Created by OS or Compiler

----------------------------------------------------------
Comparison Table:
----------------------------------------------------------

Feature            Package            Folder
----------------------------------------------------------
Type               Logical            Physical
Language           Java               Operating System
Purpose            Organize Classes   Organize Files
Keyword            package            No Keyword
Location           Source Code        File System

----------------------------------------------------------
Important Note:
----------------------------------------------------------

Although package names generally match
folder names, Package and Folder are
not exactly the same thing.

A Package is logical,
while a Folder is physical.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Package Name.
2. Create Java Class.
3. Compile Program.
4. Package Folder is Created.
5. Store Class Files in Folder.
6. Execute Program.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Java Project Organization
2. Enterprise Applications
3. Banking Software
4. Android Development
5. Large Scale Systems

*/

public class pkg18 {

    public static void main(String[] args) {

        // Print Message
        System.out.println("Package is Logical, Folder is Physical.");

        /*
        Output:

        Package is Logical, Folder is Physical.

        */
    }
}