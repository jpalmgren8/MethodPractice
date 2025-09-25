package com.pluralsight;

public class Hello {
    public static void main(String[] args) {

        // Calls to each function for hello, goodbye, and good morning

    sayHello();
    sayGoodbye();
    sayGoodMorning();
    }

    // Three methods for displaying their respective string messages when called in the main method

    public static void sayHello() {
        System.out.println("Hello, World!");
    }
    public static void sayGoodbye() {
        System.out.println("Goodbye!");
    }
    public static void sayGoodMorning() {
        System.out.println("Good morning!");
    }
}
