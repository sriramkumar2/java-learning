package com.ashokit.connection;

public class Test {

    public static void method1() {

        System.out.println("Method 1 started");

        try {
            method2();
        }
        catch (ArithmeticException e) {
            System.out.println("Exception handled in Method 1");
        }

        System.out.println("Method 1 completed");
    }

    public static void method2() {

        System.out.println("Method 2 started");

        method3();

        System.out.println("Method 2 completed");
    }

    public static void method3() {

        System.out.println("Method 3 started");

        int result = 10 / 0;

        System.out.println("Method 3 completed");
    }

    public static void main(String[] args) {

        System.out.println("Main started");

        method1();

        System.out.println("Main completed");
    }
}