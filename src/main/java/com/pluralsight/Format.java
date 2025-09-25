package com.pluralsight;

public class Format {
    public static void main(String[] args) {

        // Method call for formatName, input being Homer Simpson for the name

        System.out.println(formatName("Homer","Simpson"));
    }
    public static String formatName(String first, String last) {

        // Return statement for altering the order of the inputted first and last names

        return (last + first);
    }
}
