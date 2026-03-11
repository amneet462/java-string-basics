
 public class StringBasics {

    public static void main(String[] args) {

        // Scanner sc = new Scanner(System.in);

        // // 1. String Declaration
        // String s1 = "Hello";
        // String s2 = new String("World");

        // System.out.println("String 1: " + s1);
        // System.out.println("String 2: " + s2);

        // // 2. String Input
        // System.out.print("Enter a string: ");
        // String input = sc.nextLine();
        // System.out.println("You entered: " + input);

        // // 3. length() function
        // System.out.println("Length of string: " + input.length());

        // // 4. charAt() function
        // System.out.println("Character at index 2: " + input.charAt(2));

        // // 5. String + int
        // int num = 10;
        // String result = input + num;
        // System.out.println("String + int: " + result);

        // // 6. char + String
        // char ch = 'A';
        // String res2 = ch + input;
        // System.out.println("Char + String: " + res2);

        // // 7. substring()
        // System.out.println("Substring (0,3): " + input.substring(0,3));

        // // 8. indexOf()
        // System.out.println("Index of 'a': " + input.indexOf('a'));

        // // 9. Built-in functions
        // System.out.println("Uppercase: " + input.toUpperCase());
        // System.out.println("Lowercase: " + input.toLowerCase());
        // System.out.println("Trimmed string: " + input.trim());

        // sc.close();
        String s="agabbccd";
        //count the frequency of each character in the string
        // int[] freq=new int[26];
        // for(int i=0;i<s.length();i++){
        //     char ch=s.charAt(i);
        //     freq[ch-'a']++;
        // }
        // for(int i=0;i<26;i++){
        //     if(freq[i]>0){
        //         System.out.println((char)(i+'a')+"->"+freq[i]);
        //     }
        // }
        //Question Reverse 
                String sentence = "Java is powerful";

        String[] words = sentence.split(" ");

        for(int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
    }
}