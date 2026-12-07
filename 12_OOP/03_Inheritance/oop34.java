// ---------------- Composition in Java ----------------

/*

Definition:
-----------
Composition is a special type of
HAS-A Relationship where one Object
strongly owns another Object.

In Composition, the Child Object
cannot exist without the Parent Object.

----------------------------------------------------------
Meaning:
----------------------------------------------------------

One Object completely owns another Object.

If Parent Object is destroyed,
Child Object is also destroyed.

----------------------------------------------------------
Real Life Example:
----------------------------------------------------------

House HAS-A Room

If House is destroyed,
Rooms are also destroyed.

----------------------------------------------------------
Why Composition is Needed?
----------------------------------------------------------

1. Strong Ownership
2. Better Security
3. Better Encapsulation
4. Real World Modeling
5. Controlled Object Creation

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Strong HAS-A Relationship
2. Dependent Objects
3. Same Life Cycle
4. Child Object created inside Parent
5. Child Object cannot exist independently

----------------------------------------------------------
Difference from Aggregation:
----------------------------------------------------------

Aggregation:
-------------
Teacher can exist without Department.

Composition:
-------------
Room cannot exist without House.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Room Class.
2. Create House Class.
3. Create Room Object inside House.
4. Create House Object.
5. Access Room Method.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. House and Room
2. Car and Engine Parts
3. Computer and CPU
4. Library and Shelves
5. Banking Systems

*/

class Room {

    // Method
    void display() {
        System.out.println("Room Created");
    }
}

class House {

    // Composition
    private Room room = new Room();

    // Method
    void showHouse() {

        System.out.println("House Created");
        room.display();
    }
}

public class oop34 {

    public static void main(String[] args) {

        // Create House Object
        House house = new House();

        // Call Method
        house.showHouse();

        /*
        Output:

        House Created
        Room Created

        */
    }
}