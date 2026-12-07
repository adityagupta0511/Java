// ---------------- CRUD Operations in Array ----------------

/*

Definition:
-----------
CRUD stands for:

C -> Create (Insert)
R -> Read
U -> Update
D -> Delete

These are the basic operations performed
on data stored in an array.

Example:
--------

Original Array:
10 20 30 40 50

Create:
Insert 25 at Position 2

Update:
Replace element at Position 3 with 100

Delete:
Remove element at Position 1

*/

public class arr9 {

    public static void main(String[] args) {

        // Create array with extra space
        int[] arr = new int[10];

        // Store initial elements
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        // Current number of elements
        int size = 5;

        
        // ----------- READ Operation ---------------------

        System.out.println("Original Array:");

        // Display array elements
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }


        
        // ----------------- CREATE Operation (Insert) -----------------

        // Element to insert
        int element = 25;

        // Insertion position
        int position = 2;

        // Shift elements right
        for (int i = size - 1; i >= position; i--) {
            arr[i + 1] = arr[i];
        }

        // Insert new element
        arr[position] = element;

        // Increase size
        size++;

        System.out.println("\n\nAfter Create (Insertion):");
        // Display updated array
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }



        // -------------- UPDATE Operation -------------------

        // Position to update
        int updatePosition = 3;

        // New value
        int newValue = 100;

        // Replace existing value
        arr[updatePosition] = newValue;

        System.out.println("\n\nAfter Update:");

        // Display updated array
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }



        // --------------- DELETE Operation -----------------------

        // Position to delete
        int deletePosition = 1;

        // Shift elements left
        for (int i = deletePosition; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }

        // Decrease size
        size--;

        System.out.println("\n\nAfter Delete:");
        // Display updated array
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

        /*
        Output:

        Original Array:
        10 20 30 40 50

        After Create (Insertion):
        10 20 25 30 40 50

        After Update:
        10 20 25 100 40 50

        After Delete:
        10 25 100 40 50
        */
    }
}