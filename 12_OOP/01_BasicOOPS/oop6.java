// ---------------- Block in Java ----------------

/*

Definition:
-----------
A Block is a group of statements enclosed
within curly braces { }.

Blocks are used to organize code and
control execution.

----------------------------------------------------------
Types of Blocks:
----------------------------------------------------------
1. Local Block
2. Instance Block
3. Static Block

----------------------------------------------------------
1. Local Block
----------------------------------------------------------
A Block created inside a Method.

Example:

{
    int x = 10;
    System.out.println(x);
}

----------------------------------------------------------
2. Instance Block
----------------------------------------------------------
A Block declared inside a Class but
outside all Methods and Constructors.

Characteristics:
----------------
1. Executes when Object is Created.
2. Executes before Constructor.
3. Runs every time an Object is Created.

Syntax:

{
    // Code
}

----------------------------------------------------------
3. Static Block
----------------------------------------------------------
A Block declared using static keyword.

Characteristics:
----------------
1. Executes when Class is Loaded.
2. Executes only Once.
3. Executes before main() Method.

Syntax:

static {

    // Code

}

----------------------------------------------------------
Execution Order:
----------------------------------------------------------

1. Static Block
2. main() Method
3. Instance Block
4. Constructor

----------------------------------------------------------
Why Blocks are Needed?
----------------------------------------------------------

1. Initialize Data
2. Execute Common Code
3. Reduce Repetition
4. Improve Readability

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Create Static Block.
3. Create Instance Block.
4. Create Constructor.
5. Create Objects.
6. Observe Execution Order.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Object Initialization
2. Database Driver Loading
3. Resource Initialization
4. Common Setup Logic
5. Configuration Loading

*/

class Student {

    // Static Block
    static {
        System.out.println("Static Block Executed");
    }

    // Instance Block
    {
        System.out.println("Instance Block Executed");
    }

    // Constructor
    Student() {
        System.out.println("Constructor Executed");
    }
}

public class oop6 {

    public static void main(String[] args) {

        System.out.println("Main Method Started");

        // Create First Object
        Student student1 = new Student();

        // Create Second Object
        Student student2 = new Student();

        /*
        Output:

        Static Block Executed
        Main Method Started

        Instance Block Executed
        Constructor Executed

        Instance Block Executed
        Constructor Executed

        */
    }
}