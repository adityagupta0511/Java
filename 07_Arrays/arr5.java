// ---------------- Arrange Array in Ascending Order ----------------

/*

Definition:
-----------
Arranging an array in ascending order means
sorting elements from smallest to largest.

Example:
--------

Original Array:
[50, 20, 90, 10, 70]

Ascending Order:
[10, 20, 50, 70, 90]

Methods:
--------
1. Using Nested Loops
2. Using Arrays.sort()

*/

import java.util.Arrays;

public class arr5 {

    public static void main(String[] args) {

        // Create array
        int[] arr = {50, 20, 90, 10, 70};

        // Display original array
        System.out.println("Original Array:");
        System.out.println(Arrays.toString(arr));

        
        // ----------- 1. Ascending Order Using Nested Loops --------------
       
        // Select each element
        for (int i = 0; i < arr.length; i++) {

            // Compare with remaining elements
            for (int j = i + 1; j < arr.length; j++) {

                // Swap if left element is greater
                if (arr[i] > arr[j]) {

                    // Temporary variable
                    int temp = arr[i];

                    // Swap values
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        // Display sorted array
        System.out.println("\n1. Ascending Order (Using Loop):");
        System.out.println(Arrays.toString(arr));


        
        // ------------- 2. Ascending Order Using Arrays.sort() -----------------

        // Create another array
        int[] arr2 = {50, 20, 90, 10, 70};

        // Built-in sorting method
        Arrays.sort(arr2);

        // Display sorted array
        System.out.println("\n2. Ascending Order (Using Arrays.sort()):");
        System.out.println(Arrays.toString(arr2));

    }
}