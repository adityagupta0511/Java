// ---------------- Important Array Operations in Java ----------------

/*

Definition:
-----------
An Array is a collection of similar data types
stored in contiguous memory locations.

Why Arrays?
-----------
Arrays allow us to store multiple values
using a single variable.

Example:
--------

int[] numbers = {10, 20, 30, 40, 50};

Index:
------

0   1   2   3   4
10  20  30  40  50

Important Array Operations:
---------------------------

1. length
2. Traversal
3. Arrays.toString()
4. Arrays.sort()
5. Arrays.binarySearch()
6. Arrays.fill()
7. Arrays.equals()
8. Arrays.copyOf()
9. Arrays.copyOfRange()
10. Arrays.deepToString()
11. clone()
12. System.arraycopy()
13. Reverse Array
14. Maximum Element
15. Minimum Element
16. Sum of Elements
17. Average of Elements

*/

import java.util.Arrays;

public class arr3 {

    public static void main(String[] args) {

        // Create array
        int[] arr = {50, 20, 90, 10, 70};

        System.out.println("Original Array:");

        // Display array as String
        System.out.println(Arrays.toString(arr));

        
        // ------------ 1. Array Length -------------------

        System.out.println("\n1. Array Length:");

        // Array size
        System.out.println(arr.length);


        
        // --------------- 2. Traversal Using for Loop -------------

        System.out.println("\n2. Traversal Using for Loop:");

        // Traverse using index
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }


        
        // -------------- 3. Traversal Using for-each Loop -------------
        
        System.out.println("\n\n3. Traversal Using for-each Loop:");

        // Traverse using for-each
        for (int value : arr) {
            System.out.print(value + " ");
        }


       
        // ------------- 4. Arrays.toString() --------------------------

        System.out.println("\n\n4. Arrays.toString():");

        // Convert array to String
        System.out.println(Arrays.toString(arr));

        

        // --------------- 5. Arrays.sort() ----------------------
        
        // Sort array in ascending order
        Arrays.sort(arr);

        System.out.println("\n5. Arrays.sort():");
        System.out.println(Arrays.toString(arr));

        /*
        Before:
        [50, 20, 90, 10, 70]

        After:
        [10, 20, 50, 70, 90]
        */


        
        // ------------- 6. Arrays.binarySearch() -----------------------
    
        // Search element in sorted array
        int index = Arrays.binarySearch(arr, 70);

        System.out.println("\n6. Arrays.binarySearch():");
        System.out.println("70 Found at Index = " + index);

        

        // -------------- 7. Arrays.fill() -----------------------
        
        // Create array of size 5
        int[] fillArray = new int[5];

        // Fill all positions with 100
        Arrays.fill(fillArray, 100);

        System.out.println("\n7. Arrays.fill():");
        System.out.println(Arrays.toString(fillArray));

        /*
        Output:
        [100, 100, 100, 100, 100]
        */


        
        // ----------------- 8. Arrays.equals() --------------------

        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};

        // Compare two arrays
        boolean result = Arrays.equals(a, b);

        System.out.println("\n8. Arrays.equals():");
        System.out.println(result);

        

        //----------------- 9. Arrays.copyOf() -------------------

        // Copy complete array
        int[] copy = Arrays.copyOf(arr, arr.length);

        System.out.println("\n9. Arrays.copyOf():");
        System.out.println(Arrays.toString(copy));

        

        //-------------- 10. Arrays.copyOfRange() ---------------------

        // Copy selected range
        int[] range = Arrays.copyOfRange(arr, 1, 4);

        System.out.println("\n10. Arrays.copyOfRange():");
        System.out.println(Arrays.toString(range));

        

        // -------------- 11. Arrays.deepToString() -------------------
        
        // Create 2D array
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        System.out.println("\n11. Arrays.deepToString():");

        // Convert 2D array to String
        System.out.println(Arrays.deepToString(matrix));


        
        //------------------ 12. clone() ------------------------

        // Clone array
        int[] cloneArray = arr.clone();

        System.out.println("\n12. clone():");
        System.out.println(Arrays.toString(cloneArray));

    

        // ---------------- 13. System.arraycopy() ---------------
        
        // Source array
        int[] source = {10, 20, 30, 40};

        // Destination array
        int[] destination = new int[4];

        // Copy source to destination
        System.arraycopy(
                source,
                0,
                destination,
                0,
                source.length
        );

        System.out.println("\n13. System.arraycopy():");
        System.out.println(Arrays.toString(destination));

        

        //------------------- 14. Reverse Array -------------------
        
        int[] reverseArray = {1, 2, 3, 4, 5};

        // Two-pointer variables
        int start = 0;
        int end = reverseArray.length - 1;

        // Reverse until middle
        while (start < end) {

            // Temporary variable for swapping
            int temp = reverseArray[start];

            // Swap elements
            reverseArray[start] = reverseArray[end];
            reverseArray[end] = temp;

            // Move pointers
            start++;
            end--;
        }

        System.out.println("\n14. Reverse Array:");
        System.out.println(Arrays.toString(reverseArray));

        

        // ------------------- 15. Maximum Element -----------------
        
        int[] data = {5, 9, 2, 15, 7};

        // Assume first element is maximum
        int max = data[0];

        for (int i = 1; i < data.length; i++) {

            // Find maximum value
            if (data[i] > max) {

                // Update maximum
                max = data[i];
            }
        }

        System.out.println("\n15. Maximum Element:");
        System.out.println(max);

        

        //--------------- 16. Minimum Element ---------------------

        // Assume first element is minimum
        int min = data[0];

        for (int i = 1; i < data.length; i++) {

            // Find minimum value
            if (data[i] < min) {

                // Update minimum
                min = data[i];
            }
        }

        System.out.println("\n16. Minimum Element:");
        System.out.println(min);


        
        //--------------- 17. Sum of Array Elements ---------------

        // Store total sum
        int sum = 0;

        for (int value : data) {

            // Add each element
            sum += value;
        }

        System.out.println("\n17. Sum of Array Elements:");
        System.out.println(sum);

        

        //-------------- 18. Average of Array Elements -------------------

        // Calculate average
        double average = (double) sum / data.length;

        System.out.println("\n18. Average of Elements:");
        System.out.println(average);
    }
}