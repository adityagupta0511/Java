// ---------------- Comparable Interface ----------------

/*

Definition:
-----------
Comparable is used to define
natural sorting order of objects.

Method:
--------
compareTo()

Returns:
--------
Negative -> Smaller
Zero     -> Equal
Positive -> Greater

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class Student
implements Comparable<Student>

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Class.
2. Implement Comparable.
3. Override compareTo().
4. Sort using Collections.sort().

Time Complexity:
----------------
Sorting -> O(n log n)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Student Sorting
2. Employee Sorting
3. Product Sorting

*/

import java.util.ArrayList;
import java.util.Collections;

class Student implements Comparable<Student> {

    // Student Id
    int id;

    // Constructor
    Student(int id) {
        this.id = id;
    }

    // Sorting Logic
    public int compareTo(Student s) {

        return this.id - s.id;
    }

    // Display Object
    public String toString() {

        return String.valueOf(id);
    }
}

public class col17 {

    public static void main(String[] args) {

        // Create List
        ArrayList<Student> list =
                new ArrayList<>();

        // Add Objects
        list.add(new Student(103));
        list.add(new Student(101));
        list.add(new Student(102));

        // Sort List
        Collections.sort(list);

        // Display Sorted List
        System.out.println(list);

        /*
        Output:

        [101, 102, 103]

        */

    }
}