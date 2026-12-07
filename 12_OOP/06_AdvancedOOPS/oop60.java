// ---------------- Singleton Class in Java ----------------

/*

Definition:
-----------
A Singleton Class is a Class that allows
only one Object to be created throughout
the entire program.

Only one Instance exists and is shared
everywhere.

----------------------------------------------------------
Why Singleton Class?
----------------------------------------------------------

Sometimes only one Object is needed.

Examples:

1. Database Connection
2. Logger
3. Configuration Manager
4. Cache Manager
5. Printer Spooler

----------------------------------------------------------
How to Create Singleton Class?
----------------------------------------------------------

1. Make Constructor Private.
2. Create Static Object.
3. Create Static Method.
4. Return Same Object.

----------------------------------------------------------
Rules:
----------------------------------------------------------

1. Constructor must be Private.
2. Object must be Static.
3. Object Creation controlled by Class.
4. Cannot create Object using new Keyword.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class Singleton {

    private static Singleton object =
            new Singleton();

    private Singleton() {

    }

    public static Singleton getInstance() {

        return object;
    }
}

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Singleton Class.
2. Make Constructor Private.
3. Create Static Object.
4. Create Static Method.
5. Return Same Object.
6. Verify Objects.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Database Connections
2. Logging Systems
3. Cache Management
4. Configuration Settings
5. Framework Development

*/

class Singleton {

    // Single Object
    private static Singleton object =
            new Singleton();

    // Private Constructor
    private Singleton() {

        System.out.println(
                "Singleton Object Created"
        );
    }

    // Static Method
    public static Singleton getInstance() {

        return object;
    }
}

public class oop60 {

    public static void main(String[] args) {

        // Get Object
        Singleton s1 =
                Singleton.getInstance();

        Singleton s2 =
                Singleton.getInstance();



        // Compare References
        System.out.println(
                "Same Object : "
                + (s1 == s2)
        );



        /*
        Output:

        Singleton Object Created

        Same Object : true

        */
    }
}