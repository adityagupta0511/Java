// ---------------------- Arrays in Java ----------------------

/*

Definition:
-----------
An Array is a collection of similar data type elements
stored in contiguous memory locations.

Array Characteristics:
----------------------
1. Fixed Size
2. Homogeneous Data (Same Data Type)
3. Indexed Collection
4. Fast Random Access

Why Arrays?
-----------
Without Array:

int mark1 = 85;
int mark2 = 90;
int mark3 = 78;
int mark4 = 92;
int mark5 = 88;

With Array:

int[] marks = {85, 90, 78, 92, 88};

Advantages:
-----------
1. Stores multiple values using one variable.
2. Easy access using index.
3. Easy traversal using loops.
4. Better memory management.

Array Index:
------------
Index starts from 0.

Example:

Index :  0   1   2   3   4
Value : 10  20  30  40  50

Syntax:
-------

1. Declaration

dataType[] arrayName;

Example:
int[] numbers;

--------------------------------

2. Declaration + Memory Allocation

dataType[] arrayName = new dataType[size];

Example:
int[] numbers = new int[5];

--------------------------------

3. Declaration + Initialization

dataType[] arrayName = {10,20,30};

Example:
int[] marks = {85,90,78};

*/

public class arr1 {

    public static void main(String[] args) {

        
        // ------------- Array Declaration -----------------------
        
        int[] marks;
        String[] names;
        double[] prices;
        System.out.println("Arrays Declared Successfully");


        // ------------ Array Creation with Size ---------------
        
        int[] numbers = new int[5];
        System.out.println("\nDefault Values of int Array:");

        for (int value : numbers) {
            System.out.print(value + " ");
        }


        // -------------- Default Values of Different Data Types --------------------

        double[] salary = new double[3];
        boolean[] status = new boolean[3];
        char[] grades = new char[3];
        String[] students = new String[3];

        System.out.println("\n\nDefault Value Examples:");

        System.out.println("double = " + salary[0]);   // 0.0
        System.out.println("boolean = " + status[0]);  // false
        System.out.println("char = [" + grades[0] + "]"); // empty char
        System.out.println("String = " + students[0]); // null


        // -------------- Array Initialization -------------------
        
        int[] marksArray = {85, 90, 78, 92, 88};
        String[] fruits = {
                "Apple",
                "Mango",
                "Banana"
        };

        System.out.println("\nMarks Array:");
        for (int mark : marksArray) {
            System.out.print(mark + " ");
        }

        System.out.println("\n\nFruits Array:");
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }


        // -------------- Two-Step Array Creation ----------------

        int[] arr;
        arr = new int[5];

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        System.out.println("\n\nTwo-Step Array Creation:");
        for (int value : arr) {
            System.out.print(value + " ");
        }


        // --------------- Array Length -----------------------
       
        System.out.println("\n\nLength of Array:");
        System.out.println(arr.length);


        // --------------- Traversing Using for Loop ---------------

        System.out.println("\nUsing for Loop:");
        for (int i = 0; i < marksArray.length; i++) {

            System.out.println(
                    "Index " + i +
                    " = " + marksArray[i]
            );
        }
        

        // ------------- Traversing Using for-each Loop --------------------

        System.out.println("\nUsing for-each Loop:");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }

    }
}