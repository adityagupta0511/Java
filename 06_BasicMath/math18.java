// ---------------- Check Eligibility for Voting in Java ----------------

/*

Definition:
-----------
This program checks whether a person is eligible
to vote based on their age.

Voting Eligibility Rule:
------------------------
Age >= 18  → Eligible for Voting
Age < 18   → Not Eligible for Voting

Example:
--------
Input:
Age = 20

Output:
You are Eligible for Voting.

Logic:
------
1. Take age as input from the user.
2. Check whether age is greater than or equal to 18.
3. If true, the person can vote.
4. Otherwise, the person cannot vote.

*/

import java.util.Scanner;

public class math18 {
    public static void main(String[] args) {

        // Create Scanner Object
        Scanner sc = new Scanner(System.in);

        // Take Age Input
        System.out.print("Enter Your Age: ");
        int age = sc.nextInt();

        // Check Voting Eligibility
        if (age >= 18) {
            System.out.println("You are Eligible for Voting.");

        } else {

            System.out.println("You are Not Eligible for Voting.");
            System.out.println((18 - age) + " more year(s) required.");
        }

        // Close Scanner
        sc.close();
    }
}