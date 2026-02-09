package com.langfundamentals.methods;

import java.util.Scanner;

//WAP to find areas of Triangle, Square, Rectangle & Circle.?
//area of Triangle : 1/2 * b *h
//are of square : side * side 
//area of Rectangle : Length * breadth 
//area of circle : PI * r * r

public class TypesOfMethodsDemo7 {

	double areaOfCircle(double r) {
		double arC = Math.PI * r * r;
		return arC;
	}

	double areaOfRectangle(double l, double b) {
		double arR = l * b;
		return arR;
	}

	double areaOfSquare(double s1) {
		double arS = s1 * s1;
		return arS;

	}

	double areaOfTriangle(double b, double h) {
		double arT = 0.5 * b * h;
		return arT;
	}

	public static void main(String[] args) {
		System.out.println("main method strated !");
		TypesOfMethodsDemo7 t = new TypesOfMethodsDemo7();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number ");
		double d1 = sc.nextDouble();
		System.out.println("Enter another number ");
		double d2 = sc.nextDouble();

		// calling the methods
		System.out.println("Area of Rectangle : " + t.areaOfRectangle(d1, d2));
		System.out.println("Area of Triangle : " + t.areaOfTriangle(d1, d2));
		System.out.println("Area of circle : " + t.areaOfCircle(d1));
		System.out.println("Area of Square : " + t.areaOfSquare(d2));

	}

}
