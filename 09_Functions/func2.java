// ---------------- Parts of Method ----------------

/*

Definition:
-----------
A Method is made up of different parts.

Each part has a specific role in receiving
input, performing operations, and returning
the result.

Method Structure:
-----------------

returnType methodName(parameters) {

    // Method Body

    return value;
}

Example:
--------

static int add(int a, int b) {

    return a + b;
}

Method Parts:
-------------

1. Return Type
--------------
Specifies the type of value returned by
the method.

Examples:
---------
int
double
char
boolean
String
void

Example:
--------
static int add() {

}

2. Method Name
--------------
The name used to identify and call the
method.

Example:
--------
add()
multiply()
display()

Rules:
------
1. Must start with a letter, _ or $
2. Cannot start with a number
3. Cannot use Java keywords
4. Should be meaningful

3. Parameters
-------------
Parameters are variables that receive
values from the caller.

Example:
--------
static int add(int a, int b)

Here:
-----
a and b are parameters.

4. Method Body
--------------
Contains the actual statements and logic
that perform the required task.

Example:
--------
int sum = a + b;

5. Return Statement
-------------------
Used to send a value back to the caller.

Example:
--------
return sum;

Important:
----------
A return statement is required only for
non-void methods.

Visual Representation:
----------------------
static int add(int a, int b) {

       │
       │
       ├── Return Type → int
       │
       ├── Method Name → add
       │
       ├── Parameters → int a, int b
       │
       ├── Method Body
       │
       └── Return Statement
}

Algorithm:
----------
1. Create a Method.
2. Define Return Type.
3. Give a Method Name.
4. Add Parameters if needed.
5. Write logic inside Method Body.
6. Return result using return statement.
7. Call the Method from main().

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
4. Inventory Systems
5. Software Development

*/

public class func2 {

    // Method Definition
    static int add(int a, int b) {

        // Method Body
        int sum = a + b;

        // Return Statement
        return sum;
    }

    public static void main(String[] args) {

        // Method Call
        int result = add(10, 20);

        // Display Result
        System.out.println("Sum = " + result);

        /*
        Output:
        Sum = 30
        */
    }
}