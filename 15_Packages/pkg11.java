// ---------------- Access Modifiers with Packages in Java ----------------

/*

Definition:
-----------
Access Modifiers control the accessibility
(visibility) of classes, variables,
methods, and constructors.

When Packages are used, Access Modifiers
decide which members can be accessed
inside the same package or outside packages.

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

Accessible only inside the same class.

Not accessible outside the class.

Example:

private int age = 20;

----------------------------------------------------------
2. default
----------------------------------------------------------

Accessible only inside the same package.

No keyword is used.

Example:

int marks = 90;

----------------------------------------------------------
3. protected
----------------------------------------------------------

Accessible:

✓ Inside the same package
✓ Outside package through inheritance

Example:

protected int salary = 50000;

----------------------------------------------------------
4. public
----------------------------------------------------------

Accessible from anywhere.

Example:

public String name = "Aditya";

----------------------------------------------------------
Access Modifier Accessibility Table:
----------------------------------------------------------

Modifier    Same Class   Same Package   Subclass   Other Package
---------------------------------------------------------------
private         Yes           No           No           No
default         Yes           Yes          No           No
protected       Yes           Yes          Yes          No
public          Yes           Yes          Yes          Yes

----------------------------------------------------------
Example:
----------------------------------------------------------

Class Name: Employee

public int id;
protected int salary;
int age;
private int pin;

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Class.
2. Declare Variables using Access Modifiers.
3. Create Object.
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
1. Data Security
2. Encapsulation
3. Package Management
4. Large Software Projects
5. Enterprise Applications

*/

public class pkg11 {

    // Public Variable
    public int id = 101;

    // Protected Variable
    protected int salary = 50000;

    // Default Variable
    int age = 25;

    // Private Variable
    private int pin = 1234;

    public static void main(String[] args) {

        // Create Object
        pkg11 obj = new pkg11();

        // Access Public Variable
        System.out.println("ID = " + obj.id);

        // Access Protected Variable
        System.out.println("Salary = " + obj.salary);

        // Access Default Variable
        System.out.println("Age = " + obj.age);

        // Access Private Variable
        System.out.println("PIN = " + obj.pin);

        /*
        Output:

        ID = 101
        Salary = 50000
        Age = 25
        PIN = 1234

        */
    }
}