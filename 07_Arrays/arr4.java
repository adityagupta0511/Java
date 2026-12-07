// ---------------- Search Element in Array ----------------

/*

Definition:
-----------
Searching means finding whether a particular
element exists in the array or not.

Example:
--------

Array Elements:
10 20 30 40 50

Input:
30

Output:
Element Found at Index: 2

Algorithm:
----------
1. Take the element to search from the user.
2. Traverse the array using a loop.
3. Compare each element with the search key.
4. If matched, print the index and stop.
5. If no match is found, print "Element Not Found".

*/

import java.util.Scanner;

public class arr4 {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        //------------ Create array --------------------------
        int[] arr = {10, 20, 30, 40, 50};

       
        // Display Array Elements
        System.out.println("Array Elements:");

        // Print array elements
        for (int value : arr) {
            System.out.print(value + " ");
        }

        
        // ---------------- Input Element to Search -------------
        System.out.print("\n\nEnter Element to Search: ");

        // User input
        int key = sc.nextInt();

        
        //----------------- Search Element ----------------------

        // Search status
        boolean found = false;

        // Traverse array
        for (int i = 0; i < arr.length; i++) {

            // Compare element with key
            if (arr[i] == key) {

                // Display index
                System.out.println("\nElement Found at Index: " + i);

                // Mark as found
                found = true;

                // Stop searching
                break;
            }
        }

        // Execute if element is not found
        if (!found) {
            System.out.println("\nElement Not Found");
        }

        // Close scanner
        sc.close();

    }
}