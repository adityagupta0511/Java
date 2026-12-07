// ---------------- Switch Statement in Java ----------------

/*

Definition:
-----------
The switch statement is a decision-making statement
used to select one block of code from multiple options.

Instead of writing many if-else-if conditions,
we can use a switch statement.

Syntax:
-------

switch (expression) {

    case value1:
        // code
        break;

    case value2:
        // code
        break;

    case value3:
        // code
        break;

    default:
        // code
}

Working:
--------

1. Expression is evaluated.
2. Its value is compared with each case.
3. When a matching case is found,
   its code executes.
4. break statement exits the switch block.
5. If no case matches,
   default block executes.

Important:
----------

break:
Stops execution of the switch block.

default:
Executes when no case matches.

*/

public class cond5 {

    public static void main(String[] args) {

        // Example 1 : Day Name

        int day = 3;
        System.out.println("Day Number = " + day);

        switch (day) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid Day");
        }
        System.out.println();



        // Example 2 : Calculator Operator

        char operator = '+';

        int a = 10;
        int b = 5;

        System.out.println("Operator = " + operator);

        switch (operator) {

            case '+':
                System.out.println("Addition = " + (a + b));
                break;

            case '-':
                System.out.println("Subtraction = " + (a - b));
                break;

            case '*':
                System.out.println("Multiplication = " + (a * b));
                break;

            case '/':
                System.out.println("Division = " + (a / b));
                break;

            default:
                System.out.println("Invalid Operator");
        }

        System.out.println();



        // Example 3 : Season Name

        String season = "Summer";

        System.out.println("Season = " + season);

        switch (season) {

            case "Spring":
                System.out.println("Flowers Bloom");
                break;

            case "Summer":
                System.out.println("Hot and Sunny");
                break;

            case "Autumn":
                System.out.println("Leaves Fall");
                break;

            case "Winter":
                System.out.println("Cold and Snowy");
                break;

            default:
                System.out.println("Unknown Season");
        }

        System.out.println();



        // Example 4 : Month Days

        int month = 4;

        System.out.println("Month = " + month);

        switch (month) {

            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("31 Days");
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("30 Days");
                break;

            case 2:
                System.out.println("28 or 29 Days");
                break;

            default:
                System.out.println("Invalid Month");
        }

        System.out.println();

        

        // Example 5 : Grade System

        char grade = 'B';

        System.out.println("Grade = " + grade);

        switch (grade) {

            case 'A':
                System.out.println("Outstanding");
                break;

            case 'B':
                System.out.println("Excellent");
                break;

            case 'C':
                System.out.println("Good");
                break;

            case 'D':
                System.out.println("Average");
                break;

            default:
                System.out.println("Keep Improving");
        }
    }
}