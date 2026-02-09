package com.logicalstatements;

import java.util.Scanner;

//WAP to calculate Arithmetic operations based on the symbol..?
public class TestLSDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number");
		double a = sc.nextDouble();

		System.out.println("Enter b number");
		double b = sc.nextDouble();

		double result = 0;

		System.out.println("Enter a symbol to proceed like + - * / %");
		String symb = sc.next();

		switch (symb) {
		case "+" -> result = a + b;
		case "-" -> result = a - b;
		case "*" -> result = a * b;
		case "/" -> result = a / b;
		case "%" -> result = a % b;
		default -> System.out.println("In valid symbol to proceed !");
		}

		System.out.println("The result of two numbers based on your symbol is : " + result);

	}
}
