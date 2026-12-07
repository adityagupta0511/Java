// ---------------- Multiple Inheritance Using Interface in Java ----------------

/*

Definition:
-----------
Multiple Inheritance means a Class inherits
features from more than one Parent.

Java does NOT support Multiple Inheritance
using Classes.

Java supports Multiple Inheritance
using Interfaces.

----------------------------------------------------------
Why Java Doesn't Support Multiple
Inheritance with Classes?
----------------------------------------------------------

Because of Diamond Problem.

Example:

        A
       / \
      /   \
     B     C
      \   /
       \ /
        D

If B and C both contain the same Method,
Java becomes confused about which Method
Class D should inherit.

----------------------------------------------------------
Solution:
----------------------------------------------------------

Java allows Multiple Inheritance
through Interfaces.

Because Interfaces contain Method
Declarations, not Implementations.

----------------------------------------------------------
Syntax:
----------------------------------------------------------

interface A {

}

interface B {

}

class C implements A, B {

}

----------------------------------------------------------
Advantages:
----------------------------------------------------------

1. Multiple Inheritance Support
2. Better Flexibility
3. Loose Coupling
4. Better Design
5. Code Reusability

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create Interface A.
2. Create Interface B.
3. Create Class.
4. Implement Both Interfaces.
5. Override Methods.
6. Create Object.
7. Display Output.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Banking Systems
2. Payment Gateways
3. Framework Development
4. Enterprise Applications
5. Game Development

*/

interface Camera {

    // Abstract Method
    void takePhoto();
}

interface MusicPlayer {

    // Abstract Method
    void playMusic();
}

class SmartPhone implements Camera, MusicPlayer {

    // Method Implementation
    @Override
    public void takePhoto() {
        System.out.println("Photo Captured");
    }

    // Method Implementation
    @Override
    public void playMusic() {
        System.out.println("Music Playing");
    }
}

public class oop46 {

    public static void main(String[] args) {

        // Create Object
        SmartPhone phone = new SmartPhone();

        phone.takePhoto();
        phone.playMusic();

        /*
        Output:

        Photo Captured
        Music Playing

        */
    }
}