// ---------------- Method Calling Method ----------------

/*

Definition:
-----------
Method Calling Method means one method
calling another method within the same
class or another class.

This helps in dividing a large problem
into smaller reusable methods.

Instead of writing all logic in a single
method, tasks can be distributed among
multiple methods.

Syntax:
--------

method1() {

    method2();
}

Example:
--------

static void first() {

    second();
}

static void second() {

    System.out.println("Second Method");
}

Characteristics:
----------------
1. One method can call another method.
2. Improves code reusability.
3. Makes programs modular.
4. Improves readability.
5. Reduces code duplication.

Visual Representation:
----------------------

main()
   |
   |
   └── first()
           |
           |
           └── second()
                    |
                    |
                    └── Executes Task

Working:
--------

main()
   |
   └── first()
            |
            └── second()

Execution Flow:
---------------
1. main() starts execution.
2. first() is called.
3. first() calls second().
4. second() executes.
5. Control returns to first().
6. Control returns to main().

Advantages:
-----------
1. Better Program Structure
2. Code Reusability
3. Easy Maintenance
4. Modular Programming
5. Improved Readability

Algorithm:
----------
1. Create two or more methods.
2. Call one method from another method.
3. Execute the called method.
4. Return control to the calling method.
5. Continue program execution.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Calculator Programs
2. Banking Systems
3. Student Management Systems
4. Menu Driven Programs
5. Large Software Projects

*/

public class func9 {

    // First Method
    static void first() {
        System.out.println("Inside First Method");

        // Call Second Method
        second();
    }

    // Second Method
    static void second() {
        System.out.println("Inside Second Method");
    }

    public static void main(String[] args) {

        // Call First Method
        first();

        /*
        Output:

        Inside First Method
        Inside Second Method
        */
    }
}