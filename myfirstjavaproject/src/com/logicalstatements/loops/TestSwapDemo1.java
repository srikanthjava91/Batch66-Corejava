package com.logicalstatements.loops;

//8) WAP to swap two numbers with temp variable or without third variable.
public class TestSwapDemo1 {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		int a = 10;
		int b = 20;
		int temp = 0;

		temp = a;
		a = b;
		b = temp;

		System.out.println("A value : " + a);
		System.out.println("B value : " + b);

		int a1 = 10;
		int b1 = 20;

		a1 = a1 + b1;// 30
		b1 = a1 - b1;// 30-20 = 10
		a1 = a1 - b1;// 30 -10 = 20

		System.out.println("A1 value :" + a1);
		System.out.println("B1 value : " + b1);

	}

}
