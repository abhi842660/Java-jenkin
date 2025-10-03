package com.example.adder;

public class App {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java -jar adder-app.jar <num1> <num2>");
            return;
        }
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println("Sum is: " + add(a, b));
    }

    // small method so unit test can call it
    public static int add(int a, int b) {
        return a + b;
    }
}
