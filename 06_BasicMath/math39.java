// ---------------- Find Square Root of a Number in Java ----------------

/*

Definition:
-----------
The Square Root of a number is a value that,
when multiplied by itself, gives the original number.

Formula:
--------
√n × √n = n

Examples:
----------
√25 = 5
because
5 × 5 = 25

Logic:
------

1. Take a number as input.
2. Check whether the number is negative.
3. If negative:
      Square root is not possible.
4. Otherwise:
      Use Math.sqrt() method.
5. Display the result.

*/

import java.util.Scanner;

public class math39 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Number Input
        System.out.print("Enter a Number: ");
        double num = sc.nextDouble();

        // Check Negative Number
        if (num < 0) {
            System.out.println("Square Root of a Negative Number is Not Possible");

        } else {

            // Calculate Square Root
            double squareRoot = Math.sqrt(num);

            // Display Result
            System.out.printf("Square Root of %.2f = %.4f%n", num, squareRoot);
        }

        // Close Scanner
        sc.close();
    }
}