package com.operators;

import java.util.Scanner;

//Assignment Operators
/// = += -= *= /= %=
public class TestOpDemo2 {

	public static void main(String[] args) {
		System.out.println("main method strated !");
		int a1 = 10;
		int result = 0;

		result = result + a1;
		result = result + 15;
		result = result + 100;// 125
//		result = result + 5.5; // Type mismatch: cannot convert from double to int

		result += 5.5;// result = result + 5.5;// 130
//		result = result - 3.5;//Type mismatch: cannot convert from double to int
		result -= 3.5;// 126
//		result = result * 2.5;//Type mismatch: cannot convert from double to int
		result *= 2.5;// 126 * 2.5 // 315
		result /= 2;
		result %= 5;
		System.out.println("Result : " + result);

	}
}
