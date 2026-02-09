package com.exceptionhandling;

import java.util.Scanner;

public class TestExDemo1 {

	public static void main(String[] args) {
		System.out.println("main method strated !");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Number  : ");
		int a = sc.nextInt();

		System.out.println("Enter b Number  : ");
		int b = sc.nextInt();

		try {
			System.out.println(a / b);
		} catch (ArithmeticException e) {
//			e.printStackTrace();
//			System.err.println(e.toString());
//			System.err.println(e.getMessage());
//			System.err.println(e);
		}

		System.out.println("Hello Guys, Good morning ");
		System.out.println("Have a nice day !!");
		System.out.println("main method ended !");

	}

}
