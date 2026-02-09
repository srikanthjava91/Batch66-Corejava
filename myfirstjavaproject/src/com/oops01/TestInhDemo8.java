package com.oops01;

public class TestInhDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		TestInhDemo8 t = new TestInhDemo8();
		System.out.println("Square Area: " + t.getArea(10.5));
		System.out.println("Circle Area: " + t.getArea(9.8F));
		System.out.println("Triangle Area: " + t.getArea(15.0, 5.5));

		System.out.println("main method ended");
	}

	double getArea(double height, double base) {
		return 0.5 * base * height;
	}

	double getArea(double side) {
		return side * side;
	}

	double getArea(float radius) {
		return Math.PI * radius * radius;
	}

}
