// ---------------- Command Line Arguments ----------------

/*

Definition:
-----------
Command Line Arguments are values passed
to a Java program at the time of execution.

These values are received through the
String[] args parameter of the main() method.

Command Line Arguments allow users to
provide input without using Scanner.

Syntax:
--------

public static void main(String[] args) {

    // statements
}

Here:
-----
args = Array of Strings

Each value entered after the class name
is stored as an element of the args array.

Example:
--------

Command:
java O Aditya Gupta

Stored As:

args[0] = "Aditya"
args[1] = "Gupta"

Characteristics:
----------------
1. Passed during program execution.
2. Stored as String values.
3. Received through String[] args.
4. No Scanner object required.
5. Useful for automation and scripting.

Visual Representation:
----------------------
Command:

java O Aditya Gupta

        |
        |
        └── args[]
               |
               ├── args[0] = "Aditya"
               |
               └── args[1] = "Gupta"

Working:
--------

Command:
java O Aditya Gupta

Execution:
----------
1. JVM starts the program.
2. Values after class name are collected.
3. Values are stored in args array.
4. Program accesses values using indexes.
5. Values are displayed or processed.

Important Points:
-----------------
1. All command line arguments are stored
   as Strings.

2. Numbers are also received as Strings.

Example:

java O 100
args[0] = "100"
To use as Integer:
int num = Integer.parseInt(args[0]);

3. Index starts from 0.

args[0]
args[1]
args[2]

Advantages:
-----------
1. No Need for Scanner
2. Easy Input Handling
3. Useful for Automation
4. Faster Program Execution
5. Suitable for Batch Processing

Algorithm:
----------
1. Create main() method with String[] args.
2. Pass values during execution.
3. Store values in args array.
4. Access values using indexes.
5. Display or process the values.

Time Complexity:
----------------
O(n)

Where n = Number of Arguments

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Automation Scripts
2. Batch Processing Programs
3. Server Applications
4. Utility Programs
5. Software Configuration

*/

public class func14 {

    public static void main(String[] args) {

        // Display First Argument
        System.out.println("First Argument = " + args[0]);

        // Display Second Argument
        System.out.println("Second Argument = " + args[1]);

        /*
        Run:
        java O Aditya Gupta

        Output:
        First Argument = Aditya
        Second Argument = Gupta
        */
    }
}