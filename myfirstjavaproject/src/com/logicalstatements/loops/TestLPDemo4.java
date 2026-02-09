package com.logicalstatements.loops;

import java.util.Scanner;

//3) WAP to find the given number is perfect or not ..? 
//perfect number means : sum of it's factor excluding itself is equals to the given number.
//input : 6 -> 1 2 3 = 6 
//input : 28 -> 1 2 4 7 14 = 28 
public class TestLPDemo4 {

	boolean isPerfect(int num) {
		boolean status = false;
		int sum = 0;

		for (int i = 1; i <= num / 2; i++) {
			if (num % i == 0) {
				sum = sum + i;//1 + 2 + 5 = 8 
			}
		}

		if (sum == num) {
			status = true;
		}

		return status;
	}

	void main(String[] args) {
		System.out.println("main method started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check factors : ");
		int n = sc.nextInt();// 10

		boolean isPerfect = isPerfect(n);
		if (isPerfect) {
			System.out.println("The given number is Perfect ");
		} else {
			System.out.println("The Give number is not a perfect number !");
		}

	}

}
