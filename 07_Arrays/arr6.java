// ---------------- Arrange Array in Descending Order ----------------

/*

Definition:
-----------
Arranging an array in descending order means
sorting the elements from largest to smallest.

Example:
--------

Original Array:
[50, 20, 90, 10, 70]

Descending Order:
[90, 70, 50, 20, 10]

Algorithm:
----------
1. Traverse the array using nested loops.
2. Compare the current element with remaining elements.
3. If the current element is smaller, swap them.
4. Continue until the array is sorted.
5. Print the descending order array.

*/

import java.util.Arrays;

public class arr6 {

    public static void main(String[] args) {

        // Create array
        int[] arr = {50, 20, 90, 10, 70};
        
        // Display Original Array
        System.out.println("Original Array:");

        // Convert array to String
        System.out.println(Arrays.toString(arr));

        
        //-------------- Arrange Array in Descending Order ---------------

        // Select each element
        for (int i = 0; i < arr.length; i++) {

            // Compare with remaining elements
            for (int j = i + 1; j < arr.length; j++) {

                // Swap if left element is smaller
                if (arr[i] < arr[j]) {

                    // Temporary variable
                    int temp = arr[i];

                    // Swap values
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        // Display Descending Order Array
        System.out.println("\nDescending Order Array:");
        System.out.println(Arrays.toString(arr));

    }
}