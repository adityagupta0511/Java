// -------------------- Taking Input in Java --------------------

/*

Definition:
-----------
Input means providing data to a program during execution.

Java uses the Scanner class to take input from the keyboard.

Scanner Class:
--------------
Scanner is a predefined class available in the java.util package.

Import Statement:
-----------------
import java.util.Scanner;

Scanner Object Creation:
------------------------
Scanner sc = new Scanner(System.in);

Explanation:
------------
Scanner   -> Class Name
sc        -> Reference Variable
new       -> Creates Object
System.in -> Keyboard Input Stream

Input Flow:
-----------
User
 ↓
Keyboard
 ↓
System.in
 ↓
Scanner
 ↓
Program

Common Scanner Methods:
-----------------------
nextLine()    -> String Input
next()        -> Single Word Input
nextInt()     -> Integer Input
nextFloat()   -> Float Input
nextDouble()  -> Double Input
nextLong()    -> Long Input
nextShort()   -> Short Input
nextByte()    -> Byte Input
nextBoolean() -> Boolean Input

Character Input:
----------------
Scanner does not provide nextChar().

Syntax:
-------
char ch = sc.next().charAt(0);

*/

import java.util.Scanner;

public class basic3 {

    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // String Input
        System.out.print("Enter Your Full Name : ");
        String name = sc.nextLine();
        System.out.println("Name = " + name);

        // Integer Input
        System.out.print("\nEnter Your Age : ");
        int age = sc.nextInt();
        System.out.println("Age = " + age);

        // Float Input
        System.out.print("\nEnter Product Price : ");
        float price = sc.nextFloat();
        System.out.println("Price = " + price);

        // Double Input
        System.out.print("\nEnter Salary : ");
        double salary = sc.nextDouble();
        System.out.println("Salary = " + salary);

        // Long Input
        System.out.print("\nEnter Population : ");
        long population = sc.nextLong();
        System.out.println("Population = " + population);

        // Character Input
        System.out.print("\nEnter Grade : ");
        char grade = sc.next().charAt(0);
        System.out.println("Grade = " + grade);

        // Boolean Input
        System.out.print("\nAre You a Student? (true/false) : ");
        boolean isStudent = sc.nextBoolean();
        System.out.println("Student Status = " + isStudent);

        // Close Scanner
        sc.close();
    }
}