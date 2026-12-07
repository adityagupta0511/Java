// ---------------- Break and Continue Keywords ----------------

/*

Definition:
-----------

break:
------
The break keyword is used to immediately
terminate (stop) a loop.

continue:
---------
The continue keyword is used to skip the
current iteration and move to the next iteration.

Difference:
-----------

break    -> Stops the loop completely.
continue -> Skips one iteration only.

*/

public class loop4 {

    public static void main(String[] args) {

        // ---------------- BREAK EXAMPLE ----------------

        System.out.println("Break Example:");
        for (int i = 1; i <= 10; i++) {

            // Stop loop when i becomes 5
            if (i == 5) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        /*
        Output:
        1 2 3 4
        */


        
        // ---------------- CONTINUE EXAMPLE ----------------

        System.out.println("Continue Example:");
        for (int i = 1; i <= 10; i++) {

            // Skip number 5
            if (i == 5) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        /*
        Output:
        1 2 3 4 6 7 8 9 10
        */

    }
}