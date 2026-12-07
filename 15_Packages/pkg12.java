// ---------------- Package Hierarchy in Java ----------------

/*

Definition:
-----------
Package Hierarchy refers to the organization
of Packages and Sub-packages in a tree-like
structure.

It helps in managing large Java projects
in a systematic and structured manner.

A hierarchy is created by separating package
names using the dot (.) operator.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

package packageName.subPackageName;

Example:

package college.student;

----------------------------------------------------------
Hierarchy Structure:
----------------------------------------------------------

college
   |
   ---> student
            |
            ---> Student.java

Package Name:
-------------
college.student

----------------------------------------------------------
Multi-level Package Hierarchy:
----------------------------------------------------------

package com.company.employee;

Structure:

com
 |
 ---> company
         |
         ---> employee
                  |
                  ---> Employee.java

----------------------------------------------------------
Real-life Example:
----------------------------------------------------------

university
 |
 ---> teacher
 |
 ---> student
 |
 ---> library

Package Names:
--------------
university.teacher
university.student
university.library

----------------------------------------------------------
Benefits of Package Hierarchy:
----------------------------------------------------------

1. Better Code Organization
2. Easy Navigation
3. Easy Maintenance
4. Scalability
5. Professional Project Structure

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Main Package.
2. Create Sub-package.
3. Create Class inside Package.
4. Compile Program.
5. Use Package in Application.
6. Execute Program.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Enterprise Applications
2. Banking Systems
3. E-Commerce Projects
4. Hospital Management Systems
5. Educational Software

*/

package com.company.employee;

public class pkg12 {

    // Method to Display Package Information
    public void show() {

        // Print Message
        System.out.println("Package Hierarchy Example");
    }
}

/*

Folder Structure:
-----------------

com
 |
 ---> company
         |
         ---> employee
                  |
                  ---> L.class

Compilation:
------------

javac -d . L.java

*/