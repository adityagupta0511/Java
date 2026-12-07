// ---------------- Encapsulation in Java ----------------

/*

Definition:
-----------
Encapsulation is the process of binding
Data (Variables) and Methods together
into a single unit.

In Java, Encapsulation is achieved by:

1. Declaring Variables as private
2. Providing public Methods to access them

These Methods are called:
1. Getter Method
2. Setter Method

----------------------------------------------------------
Real Life Example:
----------------------------------------------------------

ATM Machine

User cannot directly access the
money inside the machine.

Access is provided through:

1. Withdraw
2. Deposit
3. Balance Check

This is Encapsulation.

----------------------------------------------------------
Why Encapsulation is Needed?
----------------------------------------------------------

1. Data Security
2. Data Hiding
3. Better Control
4. Easy Maintenance
5. Increased Flexibility

----------------------------------------------------------
How to Achieve Encapsulation?
----------------------------------------------------------

Step 1:
--------
Make Variables private.

Step 2:
--------
Create public Getter Methods.

Step 3:
--------
Create public Setter Methods.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class Student {

    private String name;

    public void setName(String name) {

        this.name = name;
    }

    public String getName() {

        return name;
    }
}

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Data Hiding
2. Improved Security
3. Better Code Management
4. Easy Validation
5. Increased Reusability

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Variables as private.
3. Create Setter Methods.
4. Create Getter Methods.
5. Create Object.
6. Set Values.
7. Get Values.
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

public class oop17 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student();

        // Set Values
        student.setName("Aditya");
        student.setRollNumber(101);

        // Get Values
        System.out.println("Name : " + student.getName());
        System.out.println("Roll Number : " + student.getRollNumber());

        /*
        Output:

        Name : Aditya
        Roll Number : 101

        */
    }
}