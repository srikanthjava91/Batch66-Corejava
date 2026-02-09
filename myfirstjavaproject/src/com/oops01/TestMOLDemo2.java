package com.oops01;

public class TestMOLDemo2 {

	void main(String[] args) {
		System.out.println("main method strated ");
		addition();
		addition(10);
		addition(10.5F);
		// The method addition(int, float) is ambiguous for the type TestMOLDemo2
//		addition(10, 10);
	}

//	void addition(int a, int b) {
//		System.out.println("addition with int int args");
//	}

	void addition(int a, float b) {
		System.out.println("addition with int float args");
	}

	void addition(float a, int b) {
		System.out.println("addition with float int args");
	}

//	void addition(float a, float b) {
//		System.out.println("addition with float float args");
//	}

	void addition() {
		System.out.println("addition method with no arg");
	}

	void addition(int a) {
		System.out.println("addition method with int arg ");
	}

	void addition(double a) {
		System.out.println("addition method with double arg ");
	}

	void addition(float a) {
		System.out.println("addition method with float arg ");
	}

	void addition(long a) {
		System.out.println("addition method with long arg ");
	}

}
