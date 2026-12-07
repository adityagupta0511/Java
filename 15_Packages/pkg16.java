// ---------------- Package Naming Convention in Java ----------------

/*

Definition:
-----------
Package Naming Convention refers to the
standard rules and guidelines used for
naming packages in Java.

Following proper naming conventions makes
the code more readable, maintainable,
and professional.

----------------------------------------------------------
Why Naming Convention is Important?
----------------------------------------------------------

1. Improves Readability
2. Avoids Naming Conflicts
3. Maintains Consistency
4. Helps Team Collaboration
5. Follows Industry Standards

----------------------------------------------------------
Rules for Package Naming:
----------------------------------------------------------

Rule 1:
-------
Use only lowercase letters.

Correct:
--------
package student;

Incorrect:
----------
package Student;

----------------------------------------------------------
Rule 2:
-------
Do not use spaces.

Correct:
--------
package studentmanagement;

Incorrect:
----------
package student management;

----------------------------------------------------------
Rule 3:
-------
Use meaningful names.

Correct:
--------
package banking;

Incorrect:
----------
package abc;

----------------------------------------------------------
Rule 4:
-------
Use reverse domain naming convention
for large projects.

Example:
--------

com.google.maps

org.apache.tomcat

com.company.project

----------------------------------------------------------
Rule 5:
-------
Avoid Java reserved keywords.

Incorrect:
----------
package class;
package int;

----------------------------------------------------------
Common Naming Styles:
----------------------------------------------------------

Simple Package:

package student;

----------------------------------------------------------

Multiple Level Package:

package college.student;

----------------------------------------------------------

Reverse Domain Package:

package com.company.employee;

----------------------------------------------------------
Examples:
----------------------------------------------------------

package banking;

package hospital.management;

package com.company.project;

package com.google.android;

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Identify Project Name.
2. Choose Meaningful Package Name.
3. Use Lowercase Letters.
4. Avoid Spaces and Keywords.
5. Follow Reverse Domain Style.
6. Create Package Structure.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Enterprise Applications
2. Android Development
3. Banking Software
4. Web Applications
5. Large Java Projects

*/

package com.company.project;

public class pkg16 {

    // Method to Display Message
    public void show() {

        // Print Message
        System.out.println("Package Naming Convention Example");
    }
}

/*

Example Package Names:
----------------------

student

banking

hospital.management

com.company.project

org.apache.tomcat

*/