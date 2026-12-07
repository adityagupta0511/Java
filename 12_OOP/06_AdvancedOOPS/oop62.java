// ---------------- Anonymous Object in Java ----------------

/*

Definition:
-----------
An Anonymous Object is an Object that
does not have any Reference Variable.

The Object is created and used immediately.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

new ClassName().methodName();

Example:

new Student().display();

----------------------------------------------------------
Why Anonymous Object?
----------------------------------------------------------

If an Object is required only once,
there is no need to create a Reference Variable.

This saves memory and code.

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. No Reference Variable
2. Used Only Once
3. Cannot Be Reused
4. Created and Used Immediately
5. Eligible for Garbage Collection

----------------------------------------------------------
Normal Object:
----------------------------------------------------------

Student student = new Student();

student.display();

----------------------------------------------------------
Anonymous Object:
----------------------------------------------------------

new Student().display();

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Class.
2. Create Method.
3. Create Anonymous Object.
4. Call Method.
5. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. One Time Method Calls
2. Testing
3. Utility Operations
4. Event Handling
5. Framework Development

*/

class Student {

    // Method
    void display() {

        System.out.println("Student Information");
    }
}

public class oop62 {

    public static void main(String[] args) {

        // Anonymous Object
        new Student().display();

        /*
        Output:

        Student Information

        */
    }
}