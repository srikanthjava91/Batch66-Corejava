package com.operators;

import java.util.Scanner;

//Arithmetic Operators 
//+ - * / %
public class TestOpDemo1 {

	public static void main(String args[]) {
		System.out.println("Hello main method started");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a1 number ");
		int a1 = sc.nextInt();// 50

		System.out.println("Enter a2 number ");
		int a2 = sc.nextInt();// 45
		// BODMAS
//		System.out.println("Addition of two numbers : " + a1 + a2);// 5045
		System.out.println("Addition of two numbers : " + (a1 + a2));// 95

		// The operator - is undefined for the argument type(s) String, int
//		System.out.println("Subtraction of two numbers : " + a1-a2);
		System.out.println("Subtraction of two numbers : " + (a1 - a2));

		System.out.println("Multiplication of two numbers : " + a1 * a2);

		// 32/5= 6
		System.out.println("Division of two numbers : " + a1 / a2);// quotient
		// 32%5 = 2
		System.out.println("Modulus of two numbers : " + a1 % a2);// reminder

	}
}
