package com.operators;

import java.util.Scanner;

public class TestOpDemo10 {

	public static void main(String[] args) {
		int a = 100;
		int b = 20;
		int c = 30;
		int max = (a > b) ? (a > c ? a : c) : (b > c ? b : c);
		System.out.println(max);

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int age = sc.nextInt();
		String isEligible = (age > 18) ? "Yes" : "NO";
		System.out.println("Is eligible for Driving : " + isEligible);

	}

}
