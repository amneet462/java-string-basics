// File: Importantconcepts.java
// Demonstrates compile-time and runtime string polymorphism

class StringOperations {
    // Compile-time polymorphism: Method Overloading
    void display(String s) {
        System.out.println("String: " + s);
    }

    void display(String s, int times) {
        System.out.println("String repeated " + times + " times:");
        for (int i = 0; i < times; i++) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
}

// Runtime polymorphism: Method Overriding
class UpperCaseString extends StringOperations {
    @Override
    void display(String s) {
        System.out.println("Uppercase String: " + s.toUpperCase());
    }
}

class LowerCaseString extends StringOperations {
    @Override
    void display(String s) {
        System.out.println("Lowercase String: " + s.toLowerCase());
    }
}

public class Importantconcepts {
    public static void main(String[] args) {
        // Compile-time polymorphism (overloading)
        StringOperations ops = new StringOperations();
        ops.display("Hello");
        ops.display("Hello", 3);

        // Runtime polymorphism (overriding)
        StringOperations ref;

        ref = new UpperCaseString();
        ref.display("Hello World");

        ref = new LowerCaseString();
        ref.display("Hello World");
    }
}