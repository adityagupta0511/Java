// ---------------------- Data Types in Java ----------------------

/*

Definition:
-----------
A Data Type specifies:

1. What type of data can be stored.
2. How much memory is required.
3. What operations can be performed.

Types of Data Types:
--------------------
1. Primitive Data Types
2. Non-Primitive (Reference) Data Types

---------------------------------------------------------

Primitive Data Types:
---------------------
Predefined by Java.

Types:
------
byte    -> 1 Byte
short   -> 2 Bytes
int     -> 4 Bytes
long    -> 8 Bytes
float   -> 4 Bytes
double  -> 8 Bytes
char    -> 2 Bytes
boolean -> true / false

---------------------------------------------------------

Non-Primitive Data Types:
-------------------------
Created by Programmer or Java Library.

Examples:
---------
String
Array
Class
Object
Interface


*/

public class basic4 {

    public static void main(String[] args) {

        // byte Data Type
        byte age = 25;
        System.out.println("Byte Value = " + age);

        // short Data Type
        short population = 32000;
        System.out.println("Short Value = " + population);

        // int Data Type
        int marks = 95;
        System.out.println("Integer Value = " + marks);

        // long Data Type
        long mobileNumber = 9876543210L;
        System.out.println("Long Value = " + mobileNumber);

        // float Data Type
        float price = 99.99f;
        System.out.println("Float Value = " + price);

        // double Data Type
        double salary = 45678.98765;
        System.out.println("Double Value = " + salary);

        // char Data Type
        char grade = 'A';
        System.out.println("Character Value = " + grade);

        // boolean Data Type
        boolean isStudent = true;
        System.out.println("Boolean Value = " + isStudent);

        // String Data Type
        String name = "Aditya Gupta";
        System.out.println("String Value = " + name);

        // Array Data Type
        int numbers[] = {10, 20, 30, 40, 50};

        System.out.println("First Element  = " + numbers[0]);
        System.out.println("Second Element = " + numbers[1]);
        System.out.println("Third Element  = " + numbers[2]);

        // Object Creation
        Student s1 = new Student();

        // Assign Value
        s1.name = "Rahul";

        // Print Object Data
        System.out.println("Student Name = " + s1.name);
    }
}


// ---------------- Custom Class ----------------

class Student {

    // Instance Variable
    String name;
}