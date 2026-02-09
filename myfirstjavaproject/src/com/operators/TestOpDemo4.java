package com.operators;

// Unary Operators 
//+ - ++ -- 
public class TestOpDemo4 {

	void main() {
		System.out.println("Hello main method TestOpDemo4");

		int x = 5;
		int y = 6;

		System.out.println(x--);// 5 --> 4
		System.out.println(--x);// 3
		System.out.println(++y);// 7
		System.out.println(y++);// 7 --> 8

		System.out.println("x value : " + x);// 3
		System.out.println("y value : " + y);// 8

		System.out.println(x++ + y-- + --y + ++x);
		// 5 6 --> 7 --> 8
		System.out.println(++y + ++x + x++ + ++y);// 27
		// 7 6 = 13 - 7 + 8
		System.out.println(--y + --x - ++x + ++y);

	}

}
