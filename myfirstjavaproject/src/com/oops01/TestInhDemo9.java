package com.oops01;

class TestA1 {

	int addition(int a, int b) {
		return a + b;
	}
}

class TestB1 extends TestA1 {

	double addition(double a, double b) {
		return a + b;
	}

}

public class TestInhDemo9 {

	public static void main(String[] args) {
		TestB1 obj = new TestB1();

		System.out.println(obj.addition(10, 20)); // calls parent method
		System.out.println(obj.addition(10.5, 20.5));

	}

}