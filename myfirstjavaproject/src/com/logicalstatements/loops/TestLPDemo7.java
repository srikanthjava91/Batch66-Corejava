package com.logicalstatements.loops;

import java.util.Scanner;

// WAP to print factorial of given number using recursion..? 
public class TestLPDemo7 {

	static int findfact(int n) {
		if (n == 0 || n == 1)
			return 1;
		return n * findfact(n - 1);
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number  ");
		int n = sc.nextInt();

		int fact = findfact(n);
		System.out.println("The given number's factorial is : " + fact);
		System.out.println("main method started ");
		sc.close();
	}
}
