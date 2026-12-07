// ---------------- Return Statement ----------------

/*

Definition:
-----------
The return statement is used to send a
value back from a method to the caller.

When a return statement executes, the
method immediately terminates and control
returns to the calling statement.

The return statement is mainly used in
Non-Void Methods.

Syntax:
--------

return value;

Example:
--------

static int add(int a, int b) {

    return a + b;
}

Characteristics:
----------------
1. Returns a value from a method.
2. Used in Non-Void Methods.
3. Terminates the method execution.
4. The returned value can be stored
   in a variable.
5. Data type of returned value must
   match the return type of the method.

Visual Representation:
----------------------

add(10, 20)
      |
      |
      └── Calculates 30
               |
               |
               └── return 30
                        |
                        |
                        └── Sent Back to Caller

Working:
--------

Method:

static int add(int a, int b) {

    return a + b;
}

Method Call:

int result = add(10, 20);

Here:
-----
1. add() calculates 30.
2. return sends 30 back.
3. 30 is stored in result.

Important Points:
-----------------
1. A Non-Void Method must return a value.
2. A Void Method does not need a return value.
3. Multiple return statements can exist,
   but only one executes at a time.
4. Code written after return is unreachable.

Example:

return 10;

// Invalid Statement
System.out.println("Hello");

Algorithm:
----------
1. Create a Non-Void Method.
2. Perform the required operation.
3. Use return to send the result.
4. Call the method.
5. Store the returned value.
6. Display the result.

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
3. Student Result Systems
4. Scientific Calculations
5. Data Processing Programs

*/

public class func6 {

    // Method Using Return Statement
    static int add(int a, int b) {

        // Return Sum
        return a + b;
    }

    public static void main(String[] args) {

        // Store Returned Value
        int result = add(10, 20);

        // Display Result
        System.out.println("Sum = " + result);

        /*
        Output:
        Sum = 30
        */
    }
}