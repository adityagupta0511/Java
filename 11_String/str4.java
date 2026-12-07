// ---------------- String Modification Methods in Java ----------------

/*

Definition:
-----------
String Modification Methods are used to
access, convert, extract, replace, split,
and manipulate String data.

Important:
----------
String is Immutable.

Whenever a modification method is used:

1. Original String is not changed.
2. A new String object is created.
3. Modified String is returned.

Topics Covered:
---------------
1. length()
2. charAt()
3. toUpperCase()
4. toLowerCase()
5. trim()
6. substring()
7. replace()
8. split()
9. toCharArray()

----------------------------------------------------------
1. length()
----------------------------------------------------------

Used to find the total number of
characters in a String.

Syntax:
-------
stringName.length();

Return Type:
------------
int

Example:
--------
String s = "Java";
s.length();

Output:
-------
4

----------------------------------------------------------
2. charAt()
----------------------------------------------------------

Used to access a character using index.

Syntax:
-------
stringName.charAt(index);

Return Type:
------------
char

Example:
--------
String s = "JAVA";
s.charAt(2);

Output:
-------
V

----------------------------------------------------------
3. toUpperCase()
----------------------------------------------------------

Used to convert all characters into
uppercase letters.

Syntax:
-------
stringName.toUpperCase();

Return Type:
------------
String

Example:
--------

java

↓

JAVA

----------------------------------------------------------
4. toLowerCase()
----------------------------------------------------------

Used to convert all characters into
lowercase letters.

Syntax:
-------
stringName.toLowerCase();

Return Type:
------------
String

Example:
--------

JAVA

↓

java

----------------------------------------------------------
5. trim()
----------------------------------------------------------

Used to remove leading and trailing spaces.

Syntax:
-------
stringName.trim();

Return Type:
------------
String

Example:
--------

"   Java   "

↓

"Java"

----------------------------------------------------------
6. substring()
----------------------------------------------------------

Used to extract a part of a String.

Syntax:
-------
stringName.substring(startIndex);
stringName.substring(startIndex,endIndex);

Return Type:
------------
String

Example:
--------

Programming

substring(3)

↓

gramming

----------------------------------------------------------
7. replace()
----------------------------------------------------------

Used to replace characters or words.

Syntax:
-------
stringName.replace(old,new);

Return Type:
------------
String

Example:
--------

banana

replace('a','o')

↓

bonono

----------------------------------------------------------
8. split()
----------------------------------------------------------

Used to divide a String into multiple parts.

Syntax:
-------
stringName.split(regex);

Return Type:
------------
String[]

Example:
--------

Java,Python,C++

↓

Java
Python
C++

----------------------------------------------------------
9. toCharArray()
----------------------------------------------------------

Used to convert String into character array.

Syntax:
-------
stringName.toCharArray();

Return Type:
------------
char[]

Example:
--------

JAVA

↓

[J, A, V, A]

----------------------------------------------------------
Algorithm:
----------------------------------------------------------
1. Create a String.
2. Find length.
3. Access character using charAt().
4. Convert into uppercase.
5. Convert into lowercase.
6. Remove extra spaces.
7. Extract substring.
8. Replace characters.
9. Split String.
10. Convert String into char array.
11. Display results.

Time Complexity:
----------------
length()        -> O(1)
charAt()        -> O(1)
toUpperCase()   -> O(n)
toLowerCase()   -> O(n)
trim()          -> O(n)
substring()     -> O(n)
replace()       -> O(n)
split()         -> O(n)
toCharArray()   -> O(n)

Space Complexity:
-----------------
O(n)

Applications:
-------------
1. Text Processing
2. Search Systems
3. Data Cleaning
4. User Input Handling
5. File Processing

*/

public class str4 {

    public static void main(String[] args) {

        // Original String
        String s = "   Java Programming   ";


        //-------------- length() ------------------------------

        // Find Length
        int length = s.length();

        // Display Length
        System.out.println("Length:");
        System.out.println(length);



        //---------------------- charAt() --------------------------
        
        // Access Character
        char ch = s.charAt(5);

        // Display Character
        System.out.println("\ncharAt(5):");
        System.out.println(ch);


        //----------------- trim() ----------------------------
    
        // Remove Extra Spaces
        String trimmed = s.trim();

        // Display Result
        System.out.println("\ntrim():");
        System.out.println("[" + trimmed + "]");



        //-------------------- toUpperCase() --------------------

        // Convert to Uppercase
        String upper = trimmed.toUpperCase();

        // Display Result
        System.out.println("\ntoUpperCase():");
        System.out.println(upper);


        //------------------- toLowerCase() ----------------------

        // Convert to Lowercase
        String lower = trimmed.toLowerCase();

        // Display Result
        System.out.println("\ntoLowerCase():");
        System.out.println(lower);


        //------------------ substring() --------------------------

        // Extract From Index
        String part1 = trimmed.substring(5);

        // Extract Between Indexes
        String part2 = trimmed.substring(0, 4);

        // Display Result
        System.out.println("\nsubstring(5):");
        System.out.println(part1);

        System.out.println("\nsubstring(0,4):");
        System.out.println(part2);


        //------------------- replace() ---------------------------

        // Replace Word
        String replaced =
                trimmed.replace("Java", "Python");

        // Display Result
        System.out.println("\nreplace():");
        System.out.println(replaced);


        //-------------------- split() ---------------------------

        // Split String
        String[] arr = trimmed.split(" ");

        // Display Result
        System.out.println("\nsplit():");

        for (String value : arr) {
            System.out.println(value);
        }


        
        //----------------- toCharArray() ---------------------------
        
        // Convert to Character Array
        char[] chars = trimmed.toCharArray();

        // Display Characters
        System.out.println("\ntoCharArray():");

        for (char c : chars) {
            System.out.print(c + " ");
        }



        /*
        Output:

        Length:
        22

        charAt(5):
        a

        trim():
        [Java Programming]

        toUpperCase():
        JAVA PROGRAMMING

        toLowerCase():
        java programming

        substring(5):
        Programming

        substring(0,4):
        Java

        replace():
        Python Programming

        split():
        Java
        Programming

        toCharArray():
        J A V A   P R O G R A M M I N G

        */

    }
}