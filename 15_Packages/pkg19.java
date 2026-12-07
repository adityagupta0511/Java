// ---------------- Advantages of Packages in Java ----------------

/*

Definition:
-----------
Packages are used to organize related
classes, interfaces, and sub-packages
into a single logical unit.

Packages provide several benefits
while developing Java applications.

----------------------------------------------------------
Advantages of Packages:
----------------------------------------------------------

1. Code Organization
2. Avoid Naming Conflicts
3. Better Security
4. Code Reusability
5. Easy Maintenance
6. Better Project Structure
7. Access Protection
8. Scalability

----------------------------------------------------------
1. Code Organization
----------------------------------------------------------

Packages group related classes together.

Example:

package banking;

Classes:

Account
Customer
Transaction

This makes the project easy to manage.

----------------------------------------------------------
2. Avoid Naming Conflicts
----------------------------------------------------------

Different packages can contain
classes with the same name.

Example:

college.student.Student

company.employee.Student

Both classes can exist without conflict.

----------------------------------------------------------
3. Better Security
----------------------------------------------------------

Packages work with access modifiers
to restrict access to classes and members.

Example:

private
protected
default
public

----------------------------------------------------------
4. Code Reusability
----------------------------------------------------------

Classes inside a package can be
reused in multiple programs.

Example:

import banking.Account;

----------------------------------------------------------
5. Easy Maintenance
----------------------------------------------------------

Large applications become easier
to update and manage.

----------------------------------------------------------
6. Better Project Structure
----------------------------------------------------------

Packages create a professional
project hierarchy.

Example:

com.company.project

----------------------------------------------------------
7. Access Protection
----------------------------------------------------------

Package-level access provides
additional control over visibility.

----------------------------------------------------------
8. Scalability
----------------------------------------------------------

Packages make large applications
easy to expand in the future.

----------------------------------------------------------
Disadvantages of Packages:
----------------------------------------------------------

1. Slightly Difficult for Beginners
2. Requires Proper Folder Structure
3. Compilation Commands are Longer
4. Incorrect Package Structure
   may cause Errors

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Packages.
2. Organize Related Classes.
3. Use Access Modifiers.
4. Reuse Classes.
5. Maintain Project Efficiently.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Systems
2. Hospital Management Systems
3. E-Commerce Applications
4. Enterprise Software
5. Android Applications

*/

public class pkg19 {

    public static void main(String[] args) {

        // Print Message
        System.out.println("Packages improve code organization and reusability.");

        /*
        Output:

        Packages improve code organization and reusability.

        */
    }
}