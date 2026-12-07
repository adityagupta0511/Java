// ---------------- Protected Modifier in Java ----------------

/*

Definition:
-----------
protected is an Access Modifier that allows
members to be accessed:

1. Within the Same Class
2. Within the Same Package
3. By Child Classes (Inheritance)

----------------------------------------------------------
Why Protected Modifier is Needed?
----------------------------------------------------------

Sometimes data should not be public,
but Child Classes should still be able
to access it.

In such cases, protected is used.

----------------------------------------------------------
Access Levels:
----------------------------------------------------------

private
    ↓
default
    ↓
protected
    ↓
public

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
Syntax:
----------------------------------------------------------

protected dataType variableName;

protected void methodName() {

}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Parent Class.
2. Declare Protected Variable.
3. Create Protected Method.
4. Create Child Class.
5. Access Protected Members.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Inheritance
2. Framework Development
3. Library Design
4. Banking Systems
5. Employee Management

*/

class Person {

    // Protected Variable
    protected String name = "Aditya";

    // Protected Method
    protected void display() {
        System.out.println("Name : " + name);
    }
}

class Student extends Person {

    void show() {

        // Access Protected Variable
        System.out.println("Student Name : " + name);

        // Access Protected Method
        display();
    }
}

public class oop28 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student();

        // Call Method
        student.show();

        /*
        Output:

        Student Name : Aditya
        Name : Aditya

        */
    }
}