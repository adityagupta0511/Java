// ---------------- Method Overloading in Java ----------------

/*

Definition:
-----------
Method Overloading means creating multiple
Methods with the same name in the same Class
but with different parameter lists.

It is an example of:

Compile Time Polymorphism

----------------------------------------------------------
Why Method Overloading?
----------------------------------------------------------

Sometimes we want to perform the same
operation on different types or numbers
of inputs.

Instead of creating different method names,
we use the same method name.

----------------------------------------------------------
Rules of Method Overloading:
----------------------------------------------------------

1. Method Name must be Same.
2. Parameters must be Different.

Different means:

a) Different Number of Parameters

or

b) Different Data Types

----------------------------------------------------------
Valid Overloading:
----------------------------------------------------------

add(int a, int b)

add(int a, int b, int c)

--------------------------------

show(int x)

show(String name)

----------------------------------------------------------
Invalid Overloading:
----------------------------------------------------------

int add(int a, int b)

double add(int a, int b)

Only changing return type is NOT allowed.

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Improves Readability
2. Increases Code Reusability
3. Easy Maintenance
4. Supports Compile Time Polymorphism

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Create Multiple Methods.
3. Keep Same Method Name.
4. Change Parameters.
5. Create Object.
6. Call Different Methods.
7. Display Output.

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
3. Mathematical Operations
4. Utility Classes
5. Framework Development

*/

class Calculator {

    // Method 1
    int add(int a, int b) {
        return a + b;
    }

    // Method 2
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method 3
    double add(double a, double b) {
        return a + b;
    }
}

public class oop36 {

    public static void main(String[] args) {

        // Create Object
        Calculator calculator = new Calculator();

        System.out.println(
                "Addition of Two Integers : "
                + calculator.add(10, 20)
        );

        System.out.println(
                "Addition of Three Integers : "
                + calculator.add(10, 20, 30)
        );

        System.out.println(
                "Addition of Two Doubles : "
                + calculator.add(10.5, 20.5)
        );

        /*
        Output:

        Addition of Two Integers : 30

        Addition of Three Integers : 60

        Addition of Two Doubles : 31.0

        */
    }
}