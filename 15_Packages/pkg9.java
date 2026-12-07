// ---------------- Sub-package in Java ----------------

/*

Definition:
-----------
A Package inside another Package
is called a Sub-package.

Sub-packages help organize large
Java projects in a better way.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

package package1.package2;

Example:

package college.student;

----------------------------------------------------------
Package Hierarchy:
----------------------------------------------------------

college
   |
   ---> student

Package Name:
-------------
college.student

Here:

college  -> Main Package
student  -> Sub-package

----------------------------------------------------------
Real-life Example:
----------------------------------------------------------

company
   |
   ---> employee
   |
   ---> manager

Package Names:

company.employee
company.manager

----------------------------------------------------------
How to Create a Sub-package?
----------------------------------------------------------

Step 1:
-------
Create Java File

package college.student;

public class Student {

    public void show() {

        System.out.println("Student Package");
    }
}

Step 2:
-------
Compile Program

javac -d . Student.java

Step 3:
-------
Folder Structure Created

college
   |
   ---> student
           |
           ---> Student.class

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Better Project Structure
2. Easy Navigation
3. Better Code Management
4. Scalable Applications
5. Easy Maintenance

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Main Package.
2. Create Sub-package.
3. Create Class inside Sub-package.
4. Compile Program.
5. Import Package if required.
6. Create Object.
7. Call Methods.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Software
2. E-Commerce Applications
3. Enterprise Projects
4. Student Management Systems
5. Hospital Management Systems

*/

package college.student;

public class pkg9 {

    // Method to Display Message
    public void show() {

        // Print Message
        System.out.println("This class belongs to a Sub-package.");
    }
}

/*

Compilation:
------------

javac -d . I.java

Folder Structure:
-----------------

college
   |
   ---> student
           |
           ---> I.class

*/