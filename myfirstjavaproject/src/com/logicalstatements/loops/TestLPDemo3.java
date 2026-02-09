package com.logicalstatements.loops;

import java.util.Scanner;

public class TestLPDemo3 {

	void findFactors(int n) {
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println(n);
	}

	void main(String[] args) {
		System.out.println("main method started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check factors : ");
		int n = sc.nextInt();// 10
		findFactors(n);
	}

}
