// ---------------- Delete Element from Array ----------------

/*

Definition:

Deletion means removing an element
from a specific position in an array.

Example:
Original Array:
10 20 30 40 50

Delete Element:
30 at Position 2

Updated Array:
10 20 40 50

Algorithm:
1. Create an array.
2. Specify the position to delete.
3. Shift all elements one position to the left.
4. Decrease the array size.
5. Print the updated array.

*/

public class arr8 {
  public static void main(String[] args) {

      // Create array
      int[] arr = {10, 20, 30, 40, 50};

      // Current number of elements
      int size = arr.length;

      // Position to delete (0-based index)
      int deletePosition = 2;

      // Display Original Array
      System.out.println("Original Array:");

      // Print array elements
      for (int i = 0; i < size; i++) {
          System.out.print(arr[i] + " ");
      }

      
      // Shift Elements to Left

      // Move elements one step left
      for (int i = deletePosition; i < size - 1; i++) {
          arr[i] = arr[i + 1];
      }

      // Decrease Array Size  
      size--;
 
      // Display Updated Array
      System.out.println("\n\nArray After Deletion:");

      // Print updated array
      for (int i = 0; i < size; i++) {
          System.out.print(arr[i] + " ");
      }

  }

}
