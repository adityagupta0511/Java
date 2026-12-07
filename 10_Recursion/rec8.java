// ---------------- Binary Search Using Recursion ----------------

/*

Definition:
-----------
Binary Search is a searching algorithm used
to find an element in a sorted array.

Instead of checking every element one by one,
Binary Search repeatedly divides the search
space into two halves.

Using Recursion, the method calls itself
on the left half or right half until the
element is found or the search space becomes
empty.

Important Condition:
--------------------
Binary Search works only on a Sorted Array.

Example:
--------

Array:
10 20 30 40 50 60 70

Search Key: 50

Output:
Element Found at Index 4

Working:
--------

Array:
10 20 30 40 50 60 70

Low = 0
High = 6
Mid = (0 + 6) / 2 = 3

arr[3] = 40
50 > 40

Search Right Half
Now:

Low = 4
High = 6
Mid = (4 + 6) / 2 = 5

arr[5] = 60
50 < 60

Search Left Half

Now:

Low = 4
High = 4
Mid = 4

arr[4] = 50
Element Found

Visual Representation:
----------------------

10 20 30 40 50 60 70
             ↑
           Mid

50 > 40

Search Right Half

50 60 70
   ↑
 Mid

50 < 60

Search Left Half

50
↑
Found

Recursion Formula:
------------------
binarySearch(arr, low, high, key)

Base Case:
-----------
low > high

Element Not Found

Recursive Cases:
----------------
key < arr[mid]

Search Left Half
binarySearch(arr, low, mid - 1, key)
key > arr[mid]

Search Right Half
binarySearch(arr, mid + 1, high, key)

Characteristics:
----------------
1. Uses Divide and Conquer.
2. Requires Sorted Array.
3. Faster than Linear Search.
4. Uses Recursion.
5. Efficient for Large Data Sets.

Algorithm:
----------
1. Calculate Mid Index.
2. Compare Key with Mid Element.
3. If Equal, return Index.
4. If Key is Smaller, search Left Half.
5. If Key is Greater, search Right Half.
6. Repeat until Element is Found.
7. If low > high, return -1.

Time Complexity:
----------------
Best Case:
O(1)

Average Case:
O(log n)

Worst Case:
O(log n)

Space Complexity:
-----------------
O(log n)

Because recursive calls are stored
in the Call Stack.

Advantages:
-----------
1. Very Fast Searching
2. Efficient for Large Arrays
3. Uses Divide and Conquer
4. Less Comparisons
5. Important DSA Algorithm

Applications:
-------------
1. Database Searching
2. Search Engines
3. Dictionary Lookup
4. Library Management Systems
5. Large Data Processing

*/

public class rec8 {

    // Recursive Binary Search Method
    static int binarySearch(int[] arr, int low, int high, int key) {

        // Base Case
        if (low > high) {
            return -1;
        }

        // Calculate Mid
        int mid = (low + high) / 2;

        // Element Found
        if (arr[mid] == key) {
            return mid;
        }

        // Search Left Half
        if (key < arr[mid]) {
            return binarySearch(arr, low, mid - 1, key);
        }

        // Search Right Half
        return binarySearch(arr, mid + 1, high, key);
    }

    public static void main(String[] args) {

        // Sorted Array
        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        // Element to Search
        int key = 50;

        // Perform Binary Search
        int index = binarySearch(arr, 0, arr.length - 1, key);

        // Display Result
        if (index != -1) {
            System.out.println("Element Found at Index " + index);

        } else {
            System.out.println("Element Not Found");
        }

        /*
        Output:
        Element Found at Index 4
        */
    }
}