package com.operators;

//- Logical Operators  --> are expecting conditional statements 
//&& || ! 
public class TestOpDemo6 {

	TestOpDemo6() {
		System.out.println("no args");
	}

	void main() {
		System.out.println("main method started 2 ");
		int a = 10;
		int b = 20;
		int c = 30;
		System.out.println(true && true);// true
		System.out.println(true && false);// false
		System.out.println(false && true);// false
		System.out.println(false && false);// false

		System.out.println(true || true);// true
		System.out.println(true || false);// true
		System.out.println(false || true);// true
		System.out.println(false || false);// false

		System.out.println(a > b && b > c);// false
		System.out.println(a > b && c > b);// false
		System.out.println(a < b && c > b);// true
		System.out.println(a < b && c < b); // false

		System.out.println("*************||");
		System.out.println(10 > 5 | 5 > 10);// true
		System.out.println(!(c > b));// false

	}

}
