package com.pluralsight;

public class Menu {
    public static void main(String[] args) {

        // Call for the displayMenu method

        displayMenu();
    }
    public static void displayMenu() {

        // displayMenu method for outputting a string with a menu
        // Each menu item is separated using \n formatting to start a new line

        System.out.println("=== MENU === \n1. Coffee - $3.99 \n2. Tea - $2.99 \n3. Cookie - $1.99");
    }
}
