// ---------------- What is Package in Java? ----------------

/*

Definition:
-----------
A Package in Java is a collection of related
classes, interfaces, and sub-packages.

Packages are used to organize Java programs
just like folders organize files in a computer.

A Package helps in managing large projects
by grouping similar classes together.

Example:
--------

Package -> student

Classes:
---------
Student
Marks
Result

Real-life Example:
------------------
Hospital

doctor
patient
staff

Similarly in Java:

hospital.doctor
hospital.patient
hospital.staff

----------------------------------------------------------
Syntax:
----------------------------------------------------------

package packageName;

class ClassName {

    // Variables

    // Methods

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Package.
2. Create Classes inside Package.
3. Compile the Package.
4. Import Package in another Class.
5. Create Object.
6. Call Methods.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking System
2. Hospital Management System
3. Student Management System
4. E-Commerce Applications
5. Enterprise Java Applications

*/

class PackageInfo {

    // Method to Display Information
    void show() {

        // Print Message
        System.out.println("Package is a collection of related classes.");
    }
}

public class pkg1 {

    public static void main(String[] args) {

        // Create Object
        PackageInfo obj = new PackageInfo();

        // Call Method
        obj.show();

        /*
        Output:

        Package is a collection of related classes.

        */
    }
}