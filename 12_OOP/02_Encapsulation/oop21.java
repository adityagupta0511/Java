// ---------------- Write Only Class in Java ----------------

/*

Definition:
-----------
A Write Only Class is a Class whose data
can be modified but cannot be read directly.

To create a Write Only Class:

1. Declare variables as private.
2. Provide only Setter Methods.
3. Do NOT provide Getter Methods.

----------------------------------------------------------
Why Write Only Class is Needed?
----------------------------------------------------------

Sometimes data should be stored but
should not be visible to users.

Examples:
---------
1. Password
2. ATM PIN
3. Security Code
4. Secret Key
5. OTP Storage

----------------------------------------------------------
Characteristics:
----------------------------------------------------------

1. Variables are private.
2. Setter Methods are available.
3. Getter Methods are not available.
4. Data can be modified.
5. Data cannot be read directly.

----------------------------------------------------------
Algorithm:
----------------------------------------------------------

1. Create a Class.
2. Declare Variables as private.
3. Create Setter Methods.
4. Do not create Getter Methods.
5. Create Object.
6. Store Data using Setter Methods.

Time Complexity:
----------------
O(1)

Space Complexity:
-----------------
O(1)

Applications:
-------------
1. Password Management
2. Authentication Systems
3. Banking Applications
4. Security Systems
5. User Login Systems

*/

class User {

    // Private Variable
    private String password;

    // Setter Method
    public void setPassword(String password) {
        this.password = password;
    }
}

public class oop21 {

    public static void main(String[] args) {

        // Create Object
        User user = new User();

        // Store Password
        user.setPassword("Admin@123");
        System.out.println("Password Stored Successfully");

        /*
        Output:

        Password Stored Successfully

        */
    }
}