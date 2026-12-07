// ---------------- Second Largest Element in Array ----------------

/*

Definition:
-----------
The second largest element is the element
that is smaller than the largest element
but greater than all other elements.

Example:
--------
Array:
[10, 20, 50, 40, 30]

Largest Element: 50
Second Largest Element: 40

Algorithm:
----------
1. Assume largest and secondLargest as minimum value.
2. Traverse the array.
3. If current element is greater than largest:
      - Update secondLargest with largest.
      - Update largest with current element.
4. Otherwise, if current element is greater than
   secondLargest and not equal to largest:
      - Update secondLargest.
5. Print largest and second largest elements.

Time Complexity:
----------------
O(n)

Space Complexity:
-----------------
O(1)

*/

import java.util.Arrays;

public class arr11 {

    public static void main(String[] args) {

        
        // Create Array
        int[] arr = {10, 20, 50, 40, 30};

        // Display Original Array
        System.out.println("Original Array:");
        System.out.println(Arrays.toString(arr));

        // Find Largest and Second Largest Element
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {

            // If current element is greater than largest
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            }

            // If current element is between largest and second largest
            else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }
 
        // Display Result
        System.out.println("\nLargest Element:");
        System.out.println(largest);

        System.out.println("\nSecond Largest Element:");
        System.out.println(secondLargest);

        /*
        Output:

        Original Array:
        [10, 20, 50, 40, 30]

        Largest Element:
        50

        Second Largest Element:
        40
        */
    }
}