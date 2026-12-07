// ---------------- HAS-A Relationship in Java ----------------

/*

Definition:
-----------
HAS-A Relationship represents Association
or Composition in Java.

It means one Class contains an Object
of another Class as a member.

----------------------------------------------------------
Meaning:
----------------------------------------------------------

One Object owns or uses another Object.

Example:

Car HAS-A Engine

Library HAS-A Books

Employee HAS-A Address

----------------------------------------------------------
Why HAS-A Relationship is Needed?
----------------------------------------------------------

1. Code Reusability
2. Better Program Design
3. Object Composition
4. Loose Coupling
5. Real World Modeling

----------------------------------------------------------
How HAS-A Relationship is Created?
----------------------------------------------------------

By creating an Object of one Class
inside another Class.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

class A {

}

class B {

    A object = new A();
}

----------------------------------------------------------
Real Life Example:
----------------------------------------------------------

Car
 ↓
Engine

Car HAS-A Engine

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Engine Class.
2. Create Car Class.
3. Create Engine Object inside Car.
4. Create Car Object.
5. Access Engine Method through Car.
6. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Systems
2. Employee Management
3. Library Management
4. School Management
5. E-Commerce Applications

*/

class Engine {

    // Engine Method
    void start() {
        System.out.println("Engine Started");
    }
}

class Car {

    // HAS-A Relationship
    Engine engine = new Engine();

    // Car Method
    void drive() {

        engine.start();
        System.out.println("Car is Running");
    }
}

public class oop31 {

    public static void main(String[] args) {

        // Create Car Object
        Car car = new Car();

        // Call Method
        car.drive();

        /*
        Output:

        Engine Started
        Car is Running

        */
    }
}