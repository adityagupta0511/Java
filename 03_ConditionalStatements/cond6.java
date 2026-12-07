//  --------- 06 ------------

// ternary operator.........................
import java.util.*;  

public class cond6 {

    public static void main(String args[]) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Read an integer from user
        int number = sc.nextInt();

        // Use ternary operator to check EVEN or ODD
        // If number % 2 == 0 → "EVEN", else → "ODD"
        String type = ((number % 2) == 0) ? "EVEN" : "ODD";

        // Print the result
        System.out.println(type);
    }
}

//    next switch case............