// ---------------- Read Only Class in Java ----------------

/*

Definition:
-----------
A Read Only Class is a Class whose data
can only be read but cannot be modified.

To create a Read Only Class:

1. Declare variables as private.
2. Initialize values using Constructor.
3. Provide only Getter Methods.
4. Do NOT provide Setter Methods.

----------------------------------------------------------
Why Read Only Class is Needed?
----------------------------------------------------------

Sometimes data should not be modified
after Object creation.

Examples:
---------
1. Employee ID
2. Aadhaar Number
3. PAN Number
4. Roll Number
5. Account Number

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Variables are private.
2. No Setter Methods.
3. Only Getter Methods.
4. Data cannot be changed after creation.
5. Provides Data Security.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Variables as private.
3. Create Constructor.
4. Initialize Variables.
5. Create Getter Methods.
6. Create Object.
7. Read Data using Getters.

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
3. Employee Records
4. Government Documents
5. Identity Management Systems

*/

class Student {

    // Private Variables
    private String name;
    private int rollNumber;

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

public class oop20 {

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