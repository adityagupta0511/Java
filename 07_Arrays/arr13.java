// ---------------- Merge Two Arrays in Java ----------------

/*

Definition:
-----------
Merging Arrays means combining two or more arrays into a single array.

Example:
--------
First Array:
[10, 20, 30]

Second Array:
[40, 50, 60]

Merged Array:
[10, 20, 30, 40, 50, 60]

Algorithm:
----------
1. Create two arrays.
2. Create a new array whose size is equal to
   the sum of both array sizes.
3. Copy all elements of the first array.
4. Copy all elements of the second array.
5. Print the merged array.

Formula:
--------

Merged Array Size =
First Array Length + Second Array Length

Time Complexity:
----------------
O(n + m)

where,
n = size of first array
m = size of second array

Space Complexity:
-----------------
O(n + m)

Applications:
-------------
1. Combining data from multiple sources.
2. Data processing.
3. Sorting algorithms.
4. Database operations.
5. Interview coding questions.

*/

import java.util.Arrays;

public class arr13 {
    public static void main(String[] args) {

        // Create First Array
        int[] firstArray = {10, 20, 30};

        // Create Second Array
        int[] secondArray = {40, 50, 60};

        // Display Original Arrays
        System.out.println("First Array:");
        System.out.println(Arrays.toString(firstArray));

        System.out.println("\nSecond Array:");
        System.out.println(Arrays.toString(secondArray));

        // Create Merged Array
        int[] mergedArray = new int[
                            firstArray.length
                            + secondArray.length
                        ];

        
        // Copy First Array Elements
        for (int i = 0; i < firstArray.length; i++) {
            mergedArray[i] = firstArray[i];
        }

        // Copy Second Array Elements
        for (int i = 0; i < secondArray.length; i++) {
            mergedArray[firstArray.length + i] = secondArray[i];
        }

        // Display Merged Array
        System.out.println("\nMerged Array:");
        System.out.println(Arrays.toString(mergedArray));

        /*
        Output:

        First Array:
        [10, 20, 30]

        Second Array:
        [40, 50, 60]

        Merged Array:
        [10, 20, 30, 40, 50, 60]
        */
    }
}