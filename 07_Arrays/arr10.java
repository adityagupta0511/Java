// ---------------- Copy Array in Java ----------------

/*

Definition:
-----------
Copying an array means creating a new array
containing the same elements as the original array.

Why Copy Array?
---------------
1. To create a duplicate of an array.
2. To preserve original data.
3. To modify copied array without affecting original array.

Methods:
--------
1. Arrays.copyOf()
2. clone()
3. System.arraycopy()
4. Using Loop

Syntax:
-------
int[] copy = Arrays.copyOf(originalArray, originalArray.length);

Example:
--------

Original Array:
10 20 30 40 50

Copied Array:
10 20 30 40 50

Algorithm:
----------
1. Create an original array.
2. Use Arrays.copyOf() method.
3. Store copied array in a new array.
4. Print both arrays.

*/

import java.util.Arrays;

public class arr10 {

    public static void main(String[] args) {

        
        // Create Original Array
        int[] originalArray = {10, 20, 30, 40, 50};

        // Display Original Array
        System.out.println("Original Array:");
        System.out.println(Arrays.toString(originalArray));

        // Copy Array Using Arrays.copyOf()
        int[] copiedArray = Arrays.copyOf(originalArray, originalArray.length);

        // Display Copied Array
        System.out.println("\nCopied Array:");
        System.out.println(Arrays.toString(copiedArray));

        /*
        Output:

        Original Array:
        [10, 20, 30, 40, 50]

        Copied Array:
        [10, 20, 30, 40, 50]
        */

        // Verify Both Arrays Are Different Objects
        System.out.println("\nAre Both Arrays Same Object?");
        System.out.println(originalArray == copiedArray);

        /*
        Output:
        false

        Reason:
        -------
        Both arrays contain same elements
        but occupy different memory locations.
        */
    }
}