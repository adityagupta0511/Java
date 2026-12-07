// ---------------- Access Modifiers in Java ----------------

/*

Definition:
-----------
Access Modifiers are keywords used to
control the visibility and accessibility
of Classes, Variables, Methods and
Constructors.

They help implement Data Hiding and Security.

----------------------------------------------------------
Types of Access Modifiers:
----------------------------------------------------------

1. private
2. default
3. protected
4. public

----------------------------------------------------------
1. private
----------------------------------------------------------

Accessible only within the same Class.

Example:

private int age;

----------------------------------------------------------
2. default
----------------------------------------------------------

No access modifier is written.

Accessible only within the same Package.

Example:

int age;

----------------------------------------------------------
3. protected
----------------------------------------------------------

Accessible within:

1. Same Class
2. Same Package
3. Child Class

Example:

protected int age;

----------------------------------------------------------
4. public
----------------------------------------------------------

Accessible from anywhere.

Example:

public int age;

----------------------------------------------------------
Accessibility Table:
----------------------------------------------------------

                Same   Same    Child    Other
                Class  Package Class    Package
------------------------------------------------
private          Yes     No      No       No
default          Yes     Yes     No       No
protected        Yes     Yes     Yes      No
public           Yes     Yes     Yes      Yes

----------------------------------------------------------
Why Access Modifiers are Needed?
----------------------------------------------------------

1. Data Security
2. Data Hiding
3. Controlled Access
4. Better Encapsulation
5. Better Program Design

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Variables using different
   Access Modifiers.
3. Create Methods.
4. Access Allowed Members.
5. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Systems
2. Hospital Management
3. Employee Management
4. School Management
5. Enterprise Applications

*/

class Student {

    // Private Variable
    private int age = 20;

    // Default Variable
    String city = "Lucknow";

    // Protected Variable
    protected String college = "ABC College";

    // Public Variable
    public String name = "Aditya";

    // Public Method
    public void display() {

        System.out.println("Age : " + age);
        System.out.println("City : " + city);
        System.out.println("College : " + college);
        System.out.println("Name : " + name);
    }
}

public class oop29 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student();

        // Access Public Method
        student.display();

        /*
        Output:

        Age : 20
        City : Lucknow
        College : ABC College
        Name : Aditya

        */
    }
}