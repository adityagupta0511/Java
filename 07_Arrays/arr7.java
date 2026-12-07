// ---------------- Insert Element in Array ----------------

/*

Definition:
-----------
Insertion means adding a new element
at a specific position in an array.

Example:
--------

Original Array:
10 20 30 40 50

Insert Element:
25 at Position 2

Updated Array:
10 20 25 30 40 50

Algorithm:
----------
1. Create an array with extra space.
2. Specify the element and position.
3. Shift elements one position to the right.
4. Insert the new element at the desired position.
5. Increase the array size.
6. Print the updated array.

*/

public class arr7 {
    public static void main(String[] args) {

        // Create array with extra space
        int[] arr = new int[6];

        // Store elements
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        // Current number of elements
        int size = 5;

        // Element to insert
        int element = 25;

        // Insertion position (0-based index)
        int position = 2;

        
        // Display Original Array
        System.out.println("Original Array:");

        // Print existing elements
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

        
        //  Shift Elements to Right

        // Move elements one step right
        for (int i = size - 1; i >= position; i--) {
            arr[i + 1] = arr[i];
        }

        // Insert new element at position
        arr[position] = element;

        // Increase size
        size++;

        
        // Display Updated Array
        System.out.println("\n\nArray After Insertion:");

        // Print updated array
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}