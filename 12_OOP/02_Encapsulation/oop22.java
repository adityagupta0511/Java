// ---------------- Immutable Class in Java ----------------

/*

Definition:
-----------
An Immutable Class is a Class whose
Object state cannot be changed after
the Object is created.

Once the Object is initialized,
its data cannot be modified.

----------------------------------------------------------
How to Create an Immutable Class?
----------------------------------------------------------

1. Declare Class as final.
2. Declare Variables as private.
3. Declare Variables as final.
4. Initialize Variables using Constructor.
5. Provide only Getter Methods.
6. Do NOT provide Setter Methods.

----------------------------------------------------------
Why Immutable Class is Needed?
----------------------------------------------------------

1. Data Security
2. Thread Safety
3. Easy Maintenance
4. Object State Never Changes
5. Better Reliability

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Class is final.
2. Variables are private.
3. Variables are final.
4. No Setter Methods.
5. Values assigned through Constructor.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

final class Student {

    private final String name;

    Student(String name) {

        this.name = name;
    }

    public String getName() {

        return name;
    }
}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create final Class.
2. Declare private final Variables.
3. Create Constructor.
4. Initialize Variables.
5. Create Getter Methods.
6. Do not create Setter Methods.
7. Create Object.
8. Display Data.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. String Class
2. Banking Systems
3. Employee Records
4. Identity Management
5. Configuration Objects

*/

final class Student {

    // Private Final Variables
    private final String name;
    private final int rollNumber;

    // Parameterized Constructor
    Student(String name, int rollNumber) {

        this.name = name;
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

public class oop22 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student("Aditya", 101);

        // Read Data
        System.out.println("Name : " + student.getName());
        System.out.println("Roll Number : " + student.getRollNumber());

        /*
        Output:

        Name : Aditya
        Roll Number : 101

        */
    }
}