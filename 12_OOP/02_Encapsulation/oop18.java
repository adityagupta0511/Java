// ---------------- Encapsulation Using this Keyword ----------------

/*

Definition:
-----------
Encapsulation is achieved by making
variables private and accessing them
through public Getter and Setter Methods.

The this keyword is used when the
parameter name and instance variable
name are the same.

----------------------------------------------------------
Why this Keyword is Used?
----------------------------------------------------------

Without this:

name = name;

Both names refer to the local variable.

Instance variable remains unchanged.

With this:

this.name = name;

this.name -> Instance Variable

name -> Local Variable

----------------------------------------------------------
Benefits:
----------------------------------------------------------

1. Avoids Naming Conflicts
2. Improves Readability
3. Helps in Object Initialization
4. Commonly Used in Setter Methods

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Variables as private.
3. Create Setter Methods.
4. Use this Keyword.
5. Create Getter Methods.
6. Create Object.
7. Set Values.
8. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Systems
2. Student Management Systems
3. Employee Management Systems
4. Hospital Management Systems
5. E-Commerce Applications

*/

class Student {

    // Private Variables
    private String name;
    private int rollNumber;

    // Setter Method
    public void setName(String name) {
        this.name = name;
    }

    // Setter Method
    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    // Getter Method
    public String getName() {
        return name;
    }

    // Getter Method
    public int getRollNumber() {
        return rollNumber;
    }
}

public class oop18 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student();

        // Set Values
        student.setName("Aditya");
        student.setRollNumber(101);

        // Display Values
        System.out.println("Name : " + student.getName());
        System.out.println("Roll Number : " + student.getRollNumber());

        /*
        Output:

        Name : Aditya
        Roll Number : 101

        */
    }
}