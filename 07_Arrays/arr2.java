// ---------------- Input and Output in Array ----------------

/*

    Definition:
    -----------
    Runtime Input means taking values from the user
    while the program is executing.

    Array Input:
    ------------
    Array Input means storing values into an array
    at runtime using Scanner class.

    Array Output:
    -------------
    Array Output means displaying the elements
    stored inside the array.

    Steps:
    ------
    1. Take array size from the user.
    2. Create the array.
    3. Input array elements.
    4. Display array elements using for loop.
    5. Display array elements using for-each loop.
    6. Display index and value.
    7. Display array length.

    Scanner Methods Used:
    ---------------------
    1. nextInt()
    -> Used to take integer input.

    Array Properties Used:
    ----------------------
    1. length
    -> Returns the total number of elements
        present in the array.

    Loops Used:
    -----------
    1. for Loop
    -> Used for input and output with index.

    Syntax:

    for(int i = 0; i < arr.length; i++) {

    }

    2. for-each Loop
    -> Used to access elements directly.

    Syntax:

    for(dataType variable : arrayName) {

    }

    Example:
    --------

    Input:

    Enter Array Size : 5

    Enter Array Elements:
    10
    20
    30
    40
    50

    Output:

    Array Elements:
    10 20 30 40 50

    Array Elements with Index:

    Index 0 = 10
    Index 1 = 20
    Index 2 = 30
    Index 3 = 40
    Index 4 = 50

    Length of Array:
    5

    Time Complexity:
    ----------------
    Input  : O(n)
    Output : O(n)

    Space Complexity:
    -----------------
    O(n)

*/

import java.util.Scanner;

public class arr2 {

    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        
        // 1. Input Array Size
        System.out.print("Enter Array Size: ");
        int size = sc.nextInt();

        
        // 2. Create Array
        int[] arr = new int[size];

        // 3. Input Array Elements
        System.out.println("\nEnter Array Elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // 4. Output Using for Loop
        System.out.println("\nArray Elements (Using for Loop):");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        // 5. Output Using for-each Loop
        System.out.println("\n\nArray Elements (Using for-each Loop):");

        for (int value : arr) {
            System.out.print(value + " ");
        }

        // 6. Output Using Index + Value
        System.out.println("\n\nArray Elements with Index:");

        for (int i = 0; i < arr.length; i++) {
            System.out.println(
                    "Index " + i +
                    " = " + arr[i]
            );
        }


        // 7. Array Length
        System.out.println("\nLength of Array: " + arr.length);

        // Close Scanner
        sc.close();
    }
}