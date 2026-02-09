package com.logicalstatements.loops;

import java.util.Scanner;

// WAP to print reverse number of a given number and 
//check the number is Palindrome or not ..? 
//input : 123
//output : 321 

public class TestLPDemo12 {

	int findRevNumber(int n) {
		int rev = 0;// 3 32
		int r = 0;

		while (n != 0) {
			r = n % 10;// 123%10 --> 3, 12%10 --> 2, 1%10 --> 1
			n = n / 10;// 123/10 --> 12, 12/10 --> 1, 1/10 -> 0
			rev = rev * 10 + r;// 3 --> 30 + 2 = 32, 320 + 1 = 321
		}

		return rev;
	}

	void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		int temp = n;
		int rev = findRevNumber(n);

		System.out.println("reverse number of a given number: " + rev);

		if (temp == rev) {
			System.out.println("The Given number is Palindrome !");
		} else {
			System.out.println("The given number is not a palindrome !");
		}

	}

}
