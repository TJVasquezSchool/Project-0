/**
 * A simple Calculator program to demonstrate Git and debugging.
 * 
 * Author: Your Name
 */
public class Calculator {
    
    // Add two numbers
    public static int add(int a, int b) {
        return a + b;
    }

    // Subtract two numbers
    public static int subtract(int a, int b) {
        return a - b;
    }

    // Multiply two numbers
    public static int multiply(int a, int b) {
        return a * b;
    }

    // Divide two numbers (note: no error handling yet)
    public static int divide(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {
        int x = 20;
        int y = 5;

        System.out.println("Calculator Demo:");
        System.out.println(x + " + " + y + " = " + add(x, y));
        System.out.println(x + " - " + y + " = " + subtract(x, y));
        System.out.println(x + " * " + y + " = " + multiply(x, y));
        System.out.println(x + " / " + y + " = " + divide(x, y));
    }
}
