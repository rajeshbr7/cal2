
package com.example.calculator2;

public class App {

    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {

        App app = new App();

        int a = 20;
        int b = 10;

        System.out.println("Addition = " + app.add(a, b));
        System.out.println("Subtraction = " + app.sub(a, b));
    }
}