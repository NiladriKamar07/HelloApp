package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class HelloApp {
    public static void main(String[] args) {

        // Check if arguments are provided
        String name = (args.length > 0) ? args[0] : "Guest";

        // Print the greeting
        System.out.println("Hello, " + name + "!");
    }
}