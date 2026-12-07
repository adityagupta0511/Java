// ---------------- Variables Declaration Rules in Java ----------------

/*

Definition:
-----------
A Variable is a named memory location used to store data during program execution.

Syntax:
-------
DataType variableName = value;

Example:
--------
int age = 20;
double salary = 45000.50;
char grade = 'A';
String name = "Aditya";

Variable Naming Rules:
----------------------
1. Can start with Letter, _ or $
2. Cannot start with a Number
3. Spaces are not allowed
4. Keywords cannot be used
5. Java is Case Sensitive
6. Special Characters are not allowed except _ and $
7. Variable must have a Data Type
8. Duplicate names are not allowed in the same scope
9. Use Meaningful Names
10. Follow camelCase Convention


*/

public class basic5 {

    public static void main(String[] args) {

        // Rule 1: Start with Letter, _ or $
        int age = 20;
        int _count = 5;
        int $price = 100;
        System.out.println(age);
        System.out.println(_count);
        System.out.println($price);

        // Rule 2: Cannot Start with Number
        int num1 = 10;
        System.out.println(num1);

        // Rule 3: No Spaces Allowed
        int firstName = 10;
        System.out.println(firstName);

        // Rule 4: Keywords Cannot Be Used
        int className = 5;
        System.out.println(className);

        // Rule 5: Case Sensitive Variables
        int number = 50;
        int Number = 100;
        System.out.println(number);
        System.out.println(Number);

        // Rule 6: Special Characters Not Allowed
        int user_name = 10;
        int total_price = 100;
        System.out.println(user_name);
        System.out.println(total_price);

        // Rule 7: Variable Must Have Data Type
        int marks = 95;
        System.out.println(marks);

        // Rule 8: Unique Variable Names
        int numA = 10;
        int numB = 20;
        System.out.println(numA);
        System.out.println(numB);

        // Rule 9: Meaningful Variable Names
        int studentAge = 21;
        double accountBalance = 5000.75;
        System.out.println(studentAge);
        System.out.println(accountBalance);

        // Rule 10: Follow camelCase Convention
        int studentMarks = 88;
        double totalAmount = 4500.50;
        System.out.println(studentMarks);
        System.out.println(totalAmount);
    }
}