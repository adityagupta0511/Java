// ---------------- Method in Java ----------------

/*

Definition:
-----------
A Method is a block of code that performs
a specific task.

Methods help to:

1. Reuse Code
2. Reduce Repetition
3. Improve Readability
4. Improve Program Structure

----------------------------------------------------------
Syntax:
----------------------------------------------------------

returnType methodName() {

    // Code

}

Example:

void display() {

    System.out.println("Hello Java");

}

----------------------------------------------------------
Types of Methods:
----------------------------------------------------------

1. Method Without Parameters

Example:

void display() {

    System.out.println("Hello");

}

2. Method With Parameters

Example:

void display(String name) {

    System.out.println(name);

}

3. Method With Return Type

Example:

int add(int a, int b) {

    return a + b;

}

----------------------------------------------------------
Method Components:
----------------------------------------------------------

1. Access Modifier
2. Return Type
3. Method Name
4. Parameters
5. Method Body

Example:

public int add(int a, int b) {

    return a + b;

}

----------------------------------------------------------
Why Methods are Needed?
----------------------------------------------------------

Without Methods:
----------------
Same code is written again and again.

With Methods:
-------------
Code is written once and reused many times.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Create Methods.
3. Create an Object.
4. Call Methods using Object.
5. Display Results.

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
4. E-Commerce Applications
5. Game Development

*/

class Calculator {

    // Method Without Parameters
    void welcome() {
        System.out.println("Welcome to Calculator");
    }

    // Method With Parameters
    void showNumber(int number) {
        System.out.println("Number : " + number);
    }

    // Method With Return Type
    int add(int a, int b) {
        return a + b;
    }
}

public class oop3 {

    public static void main(String[] args) {

        // Create Object
        Calculator calculator = new Calculator();

        // Call Method Without Parameters
        calculator.welcome();

        // Call Method With Parameters
        calculator.showNumber(100);

        // Call Method With Return Type
        int result = calculator.add(10, 20);
        System.out.println("Addition : " + result);

        /*
        Output:

        Welcome to Calculator
        Number : 100
        Addition : 30

        */
    }
}