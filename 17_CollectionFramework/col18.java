// ---------------- Comparator Interface ----------------

/*

Definition:
-----------
Comparator is used to define
custom sorting order.

Method:
--------
compare()

----------------------------------------------------------
Syntax:
----------------------------------------------------------

Comparator<Type>

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Class.
2. Create Comparator.
3. Sort Using Comparator.
4. Display Result.

Time Complexity:
----------------
Sorting -> O(n log n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Custom Sorting
2. Employee Management
3. Product Ranking

*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Employee {

    // Employee Id
    int id;

    // Constructor
    Employee(int id) {
        this.id = id;
    }

    // Display Object
    public String toString() {
        return String.valueOf(id);
    }
}

public class col18 {

    public static void main(String[] args) {

        // Create List
        ArrayList<Employee> list =
                new ArrayList<>();

        // Add Objects
        list.add(new Employee(105));
        list.add(new Employee(101));
        list.add(new Employee(103));

        // Sort Using Comparator
        Collections.sort(list,
                new Comparator<Employee>() {

            public int compare(
                    Employee e1,
                    Employee e2) {

                return e1.id - e2.id;
            }
        });

        // Display Sorted List
        System.out.println(list);

        /*
        Output:

        [101, 103, 105]

        */

    }
}