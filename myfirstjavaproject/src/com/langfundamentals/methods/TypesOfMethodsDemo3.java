package com.langfundamentals.methods;

import java.util.Scanner;

//2) No return type + with arguments. --> Scanner 
public class TypesOfMethodsDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		// Resource leak: 'sc' is never closed
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a number : ");
		int a = sc.nextInt();

		System.out.println("Enter another number :");
		int a1 = sc.nextInt();

		// Call by value
		addition(a, a1);
		subtraction(a, a1);
		multiplication(a, a1);
		division(a, a1);
		modulus(a, a1);

		sc.close();

	}

	static void modulus(int a, int a1) {
		System.out.println("Modulus of two numbers : " + a % a1);
	}

	static void division(int a, int a1) {
		System.out.println("Division of two numbers : " + a / a1);// Quotient
	}

	static void multiplication(int a, int a1) {
		System.out.println("multiplication of two numbers : " + a * a1);
	}

	static void subtraction(int a, int b) {
		System.out.println("SUbtraction of two numbers :" + (b - a));
	}

	// BODMAS
	static void addition(int x, int y) {
		System.out.println("Addition of two numbers : " + (x + y));
	}

}
