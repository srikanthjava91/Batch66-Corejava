package com.javaintro;

public class TestDemo1 {

    // static block 1
    static {
        System.out.println("Static block 1 called");
    }

    // static block 2
    static {
        System.out.println("Static block 2 called");
    }

    // instance block 1
    {
        System.out.println("Instance block 1 called");
    }

    // instance block 2
    {
        System.out.println("Instance block 2 called");
    }

    // main method
    public static void main(String[] args) {
        System.out.println("Main method started!");
        TestDemo1 t1 = new TestDemo1(); // Object creation → invokes instance blocks
        System.out.println("Main method ended!");
    }
}