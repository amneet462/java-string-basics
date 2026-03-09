import java.util.*;

public class StringBasics {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. String Declaration
        String s1 = "Hello";
        String s2 = new String("World");

        System.out.println("String 1: " + s1);
        System.out.println("String 2: " + s2);

        // 2. String Input
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        System.out.println("You entered: " + input);

        // 3. length() function
        System.out.println("Length of string: " + input.length());

        // 4. charAt() function
        System.out.println("Character at index 2: " + input.charAt(2));

        // 5. String + int
        int num = 10;
        String result = input + num;
        System.out.println("String + int: " + result);

        // 6. char + String
        char ch = 'A';
        String res2 = ch + input;
        System.out.println("Char + String: " + res2);

        // 7. substring()
        System.out.println("Substring (0,3): " + input.substring(0,3));

        // 8. indexOf()
        System.out.println("Index of 'a': " + input.indexOf('a'));

        // 9. Built-in functions
        System.out.println("Uppercase: " + input.toUpperCase());
        System.out.println("Lowercase: " + input.toLowerCase());
        System.out.println("Trimmed string: " + input.trim());

        sc.close();
    }
}