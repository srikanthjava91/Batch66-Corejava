package com.oops01;

public class TestInhDemo7 {

	void main(String... args) {
		System.out.println("mian method started ");
		addition("Welcome");
		addition("Hello", 'A');
		addition("Hi", 10, 20);
		addition("Hi", 10, 20, 30);
	}

	// var args
	// The variable argument type int of the method addition must be the last
	// parameter
	void addition(String s, int... numbers) {
		System.out.println("no arg addition called ");
		int sum = 0;
		for (int n : numbers) {
			sum = sum + n;
		}
		System.out.println("sum of the numbers :" + sum);
	}
}
