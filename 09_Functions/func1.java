// ---------------- What is Method in Java ----------------

/*

Definition:
-----------
A Method is a block of code that performs
a specific task.

Methods help us organize code into smaller
and reusable parts.

A Method executes only when it is called.

Why Use Methods?
----------------
1. Code Reusability
2. Better Program Structure
3. Reduces Code Duplication
4. Improves Readability
5. Easier Maintenance

Real Life Example:
------------------
Suppose you need to print "Welcome"
multiple times.

Without Method:
---------------
System.out.println("Welcome");
System.out.println("Welcome");
System.out.println("Welcome");

With Method:
------------
welcome();
welcome();
welcome();

The same code can be reused whenever needed.

Method Structure:
-----------------

returnType methodName(parameters) {

    // Method Body

}

Parts of Method:
----------------
1. Return Type
2. Method Name
3. Parameters
4. Method Body
5. Return Statement (Optional)

Syntax:
--------

returnType methodName(parameters) {

    // statements

}

Example:
--------

static void welcome() {

    System.out.println("Welcome");
}

welcome();

Algorithm:
----------
1. Create a Method.
2. Write required statements inside it.
3. Call the Method from main().
4. Method executes its task.
5. Control returns back to main().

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
4. Game Development
5. Software Development

*/

public class func1 {

    // Create Method
    static void welcome() {

        // Display Message
        System.out.println("Welcome to Java Methods");
    }

    public static void main(String[] args) {

        // Call Method
        welcome();
    }

}

/*
    Output:
    Welcome to Java Methods
*/