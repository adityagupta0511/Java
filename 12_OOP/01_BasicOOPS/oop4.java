// ---------------- Variables in Java ----------------

/*

Definition:
-----------
A Variable is a named memory location
used to store data.

The value stored in a Variable can
change during program execution.

Example:
--------

int age = 20;

Here,

age      -> Variable Name
20       -> Value
int      -> Data Type

----------------------------------------------------------
Types of Variables:
----------------------------------------------------------

1. Instance Variable
2. Local Variable
3. Static Variable

----------------------------------------------------------
1. Instance Variable
----------------------------------------------------------

Definition:
-----------
A Variable declared inside a Class
but outside all Methods is called
an Instance Variable.

Characteristics:
----------------
1. Belongs to Object
2. Separate Copy for Each Object
3. Created when Object is Created

----------------------------------------------------------
2. Local Variable
----------------------------------------------------------

Definition:
-----------
A Variable declared inside a Method,
Constructor, or Block is called a
Local Variable.

Characteristics:
----------------
1. Exists only inside the Method
2. Cannot be accessed outside Method
3. Must be initialized before use

----------------------------------------------------------
3. Static Variable
----------------------------------------------------------

Definition:
-----------
A Variable declared using static keyword
is called a Static Variable.

Characteristics:
----------------
1. Belongs to Class
2. Shared by All Objects
3. Only One Copy Exists

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Instance Variable.
3. Declare Static Variable.
4. Create a Method.
5. Declare Local Variable.
6. Create Objects.
7. Access Variables.
8. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Student Management System
2. Banking System
3. Employee Records
4. Inventory Management
5. School Management System

*/

class Student {

    // Instance Variable
    String name;

    // Static Variable
    static String college = "ABC College";

    // Method
    void display() {

        // Local Variable
        int age = 20;

        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("College : " + college);
    }
}

public class oop4 {

    public static void main(String[] args) {

        // Create First Object
        Student student1 = new Student();
        student1.name = "Aditya";

        // Create Second Object
        Student student2 = new Student();
        student2.name = "Rahul";

        // Display Details
        student1.display();
        student2.display();

        /*
        Output:

        Name : Aditya
        Age : 20
        College : ABC College

        Name : Rahul
        Age : 20
        College : ABC College

        */
    }
}