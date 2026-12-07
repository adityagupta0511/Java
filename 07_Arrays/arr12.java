// ---------------- Frequency of Elements in Array ----------------

/*

Definition:
-----------
Frequency means the number of times an element appears in an array.

Example:
--------

Array:
[10, 20, 10, 30, 20, 10]

Frequency:
10 = 3
20 = 2
30 = 1

Algorithm:
----------
1. Traverse the array.
2. Assume frequency of current element as 1.
3. Compare current element with remaining elements.
4. If a duplicate element is found:
      - Increase count.
      - Mark duplicate element as visited.
5. Print element and its frequency.

Note:
-----
Here, -1 is used as a marker to identify
already counted elements.

Time Complexity:
----------------
O(n²)

Space Complexity:
-----------------
O(1)

*/

import java.util.Arrays;

public class arr12 {
    public static void main(String[] args) {
        
        // Create Array
        int[] arr = {10, 20, 10, 30, 20, 10};
        
        // Display Original Array
        System.out.println("Original Array:");
        System.out.println(Arrays.toString(arr));

        
        // Find Frequency of Elements
        System.out.println("\nFrequency of Elements:");
        for (int i = 0; i < arr.length; i++) {

            // Skip already counted elements
            if (arr[i] == -1) {
                continue;
            }

            // Initial frequency count
            int count = 1;

            // Compare with remaining elements
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;

                    // Mark duplicate element
                    arr[j] = -1;
                }
            }

            // Display frequency
            System.out.println(arr[i] + " = " + count);
        }

        /*
        Output:

        Original Array:
        [10, 20, 10, 30, 20, 10]

        Frequency of Elements:

        10 = 3
        20 = 2
        30 = 1
        */
    }
}