package com.pluralsight;

public class CompareNumbers {
    public static void main(String[] args) {

        // Souts for calling the isEven and isPositive methods, testing 10 numbers to see if
        // they are even and positive

        System.out.println(isEven(222));
        System.out.println(isEven(91));
        System.out.println(isEven(83));
        System.out.println(isEven(7));
        System.out.println(isEven(12));

        System.out.println(isPositive(-4));
        System.out.println(isPositive(-77));
        System.out.println(isPositive(67));
        System.out.println(isPositive(33));
        System.out.println(isPositive(12.32));

    }
    public static boolean isEven(int number) {

        // If statement checking if the number inputted is even, either returning true or false

        if (number % 2 == 0) {
            return (true);
        } else {
            return  (false);
        }
    }
    public static boolean isPositive(double number) {

        // If statement checking if the number inputted is positive, either returning true or false

        if (number < 0) {
            return (true);
        } else {
            return (false);
        }
    }
}
