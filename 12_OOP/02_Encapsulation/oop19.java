// ---------------- Validation in Encapsulation ----------------

/*

Definition:
-----------
Validation is the process of checking
whether the entered data is valid
before storing it in a variable.

Validation is usually performed inside
Setter Methods.

----------------------------------------------------------
Why Validation is Needed?
----------------------------------------------------------

Without Validation:

Invalid data can be stored.

Example:

age = -10

salary = -5000

These values are incorrect.

With Validation:

Only valid data is stored.

----------------------------------------------------------
Real Life Example:
----------------------------------------------------------

Bank Account

Balance cannot be negative.

Student

Age cannot be negative.

Employee

Salary cannot be negative.

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Data Security
2. Data Accuracy
3. Prevents Invalid Inputs
4. Better Program Reliability
5. Controlled Data Access

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Variables as private.
3. Create Setter Method.
4. Check Data using if condition.
5. Store only valid data.
6. Create Getter Method.
7. Display Output.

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
    private int age;

    // Setter Method with Validation
    public void setAge(int age) {

        if (age > 0) {
            this.age = age;
        }

        else {
            System.out.println("Invalid Age");
        }
    }

    // Setter Method
    public void setName(String name) {
        this.name = name;
    }

    // Getter Method
    public String getName() {
        return name;
    }

    // Getter Method
    public int getAge() {
        return age;
    }
}

public class oop19 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student();

        // Set Values
        student.setName("Aditya");
        student.setAge(20);

        // Display Data
        System.out.println("Name : " + student.getName());
        System.out.println("Age : " + student.getAge());

        // Invalid Data
        student.setAge(-10);

        /*
        Output:

        Name : Aditya
        Age : 20

        Invalid Age

        */
    }
}