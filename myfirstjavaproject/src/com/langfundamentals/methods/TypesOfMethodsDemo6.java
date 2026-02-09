package com.langfundamentals.methods;

import java.util.Scanner;

//with return type + with arguments.--> Scanner 
//Calculator
public class TypesOfMethodsDemo6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter first number : ");
		double a = sc.nextDouble();

		System.out.println("Enter second number : ");
		double b = sc.nextDouble();

		// Calling the methods
		double add = addition(a, b);
		System.out.println("sum of the two values : " + add);

		float sub = subtraction(add, 500);
		System.out.println("DIfference of two values : " + sub);
		sc.close();

		int mul = multiplication(sub, 5);
		System.out.println("product of two numbers : " + mul);

	}

	static int multiplication(float f1, int a) {
		int pro = (int) (f1 * a);
		return pro;
	}

	static float subtraction(double a1, double a2) {
		float diff = (float) (a1 - a2);
		return diff;
	}

	static double addition(double a1, double a2) {
		double sum = 0;
		sum = a1 + a2;
		return sum;
	}
}
