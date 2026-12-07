// ---------------- Marker Interface in Java ----------------

/*

Definition:
-----------
A Marker Interface is an Interface that
does not contain any Methods or Variables.

It is used only to provide information
to the JVM or Compiler.

----------------------------------------------------------
Why Marker Interface?
----------------------------------------------------------

Marker Interfaces are used to mark a Class
with a special capability or behavior.

The JVM checks the presence of the Interface
and provides special functionality.

----------------------------------------------------------
Examples:
----------------------------------------------------------

Serializable

Cloneable

Remote

RandomAccess

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. No Methods
2. No Variables
3. Empty Interface
4. Provides Metadata
5. Used by JVM

----------------------------------------------------------
Syntax:
----------------------------------------------------------

interface InterfaceName {

}

Example:

interface MyMarker {

}

----------------------------------------------------------
How It Works?
----------------------------------------------------------

A Class implements the Marker Interface.

The JVM or Program checks whether the
Class implements that Interface.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Marker Interface.
2. Create Class.
3. Implement Marker Interface.
4. Check using instanceof.
5. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Serialization
2. Cloning
3. Remote Objects
4. Framework Development
5. Enterprise Applications

*/

interface MyMarker {

}

class Student implements MyMarker {

    void display() {
        System.out.println("Student Class");
    }
}

public class oop54 {

    public static void main(String[] args) {

        // Create Object
        Student student = new Student();

        // Check Marker Interface
        if(student instanceof MyMarker) {

            System.out.println(
                    "Marker Interface Implemented"
            );
        }

        student.display();

        /*
        Output:

        Marker Interface Implemented
        Student Class

        */
    }
}