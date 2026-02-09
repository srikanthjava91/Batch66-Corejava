package com.javaintro;

// STACK --> LIFO
public class Student1 {

    // Instance method --> stored in Heap area
    void hello() {
        System.out.println("****hello**** " + Thread.currentThread().getName());
        System.out.println("****hello**** " + Thread.currentThread());
        System.out.println("Hello guys, Good evening!");
        System.out.println("Hello guys, Good evening!");
        System.out.println("Hello guys, Good evening!");
    }

    // Main method called by the JVM
    public static void main(String[] args) {
        System.out.println("Main method started!");
        System.out.println("Student info!");
        System.out.println("****main**** " + Thread.currentThread().getName());
        System.out.println("****main**** " + Thread.currentThread());

        // Creating object of Student1
        Student1 s = new Student1();

        // Calling the static method
        welcome();

        // Calling the instance method
        s.hello();

        System.out.println("Main method ended!");
    }

    // Static method --> stored in Method Area
    public static void welcome() {
        System.out.println("****wel**** " + Thread.currentThread().getName());
        System.out.println("****wel**** " + Thread.currentThread());
        System.out.println("Welcome to Java world and Vcube");
        System.out.println("Welcome to Java world and Vcube");
        System.out.println("Welcome to Java world and Vcube");
    }
}