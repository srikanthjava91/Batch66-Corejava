package com.exceptionhandling;

import java.util.Scanner;

public class TestExDemo7 {

	public static void main(String[] args) {
		//Resource leak: 'sc' is never closed
		Scanner sc = new Scanner(System.in);
		System.out.println("enter number ");
		int a = sc.nextInt();

		try {
			System.out.println("in try ");
			System.out.println(10 / 0);
			return;
		} catch (ArithmeticException e) {
			System.out.println("in catch of Ae");
			System.err.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("in catch of E");
			System.err.println(e.getMessage());
		} finally {
			System.out.println("in finally ");
			sc.close();
		}
	}
}
