package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to print factorial of a given number using for loop ..? 
//input : 5 
//output : 120 = 5 * 4 * 3 * 2 *1 

public class TestLPDemo6 {

	static long findfactorial(int n) {
		long fact = 1;
		for (int i = n; i >= 1; i--) {
			fact = fact * i;
		}
		return fact;
	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number  ");
		int n = sc.nextInt();

		long fact = findfactorial(n);
		System.out.println("The given number's factorial is : " + fact);
		System.out.println("main method started ");

	}

}
