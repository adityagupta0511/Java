// ---------------- Enhanced for Loop (for-each Loop) in Java ----------------

/*

Definition:
-----------
The Enhanced for Loop (for-each Loop) is used to
traverse arrays and collections easily.

It automatically accesses each element one by one
without using an index variable.

Introduced In:
--------------
Java 5

Syntax:
-------

for (dataType variable : arrayName) {

    // loop body
}

Working:
--------
1. The loop picks the first element.
2. Executes the loop body.
3. Moves to the next element.
4. Continues until all elements are processed.

Advantages:
-----------
1. Easy to write.
2. Easy to read.
3. No need for index variables.
4. Reduces coding errors.

*/

import java.util.ArrayList;
import java.util.List;

public class loop5 {

    public static void main(String[] args) {

        // Example 1 : Integer Array

        int numbers[] = {10, 20, 30, 40, 50};
        System.out.println("Numbers:");

        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println();



        // Example 2 : String Array

        String fruits[] = {
                "Apple",
                "Mango",
                "Banana",
                "Orange"
        };
        System.out.println("Fruits:");

        for (String fruit : fruits) {

            System.out.println("Fruit: " + fruit);
        }
        System.out.println();



        // Example 3 : Sum of Array Elements

        int[] marks = {85, 90, 78, 92, 88};

        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }

        System.out.println("Total Marks = " + sum);

        System.out.println("Average Marks = "
                + (sum / marks.length));

        System.out.println();



        // Example 4 : Character Array

        char[] vowels = {
                'a', 'e', 'i', 'o', 'u'
        };

        System.out.println("Vowels:");
        for (char vowel : vowels) {

            System.out.print(vowel + " ");
        }
        System.out.println();

        System.out.println();



        // Example 5 : ArrayList

        List<String> cities = new ArrayList<>();

        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Chennai");

        System.out.println("Cities:");

        for (String city : cities) {

            System.out.println("City: " + city);
        }
        System.out.println();

        

        // Example 6 : Find Largest Element

        int[] values = {15, 40, 10, 75, 25};

        int largest = values[0];
        for (int value : values) {

            if (value > largest) {
                largest = value;
            }
        }
        System.out.println("Largest Value = " + largest);
    }
}