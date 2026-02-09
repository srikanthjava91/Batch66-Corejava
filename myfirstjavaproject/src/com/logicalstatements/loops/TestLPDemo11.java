package com.logicalstatements.loops;

import java.util.Scanner;

//1) WAP to print sum of all the digits & product of all the digits from a given number..?
//input : 234
//output : 9 

//234 
public class TestLPDemo11 {

	int findDigitSum(int n) {
		int sum = 0;// 7
		int r = 0;

		while (n != 0) {
			r = n % 10;// 234%10 --> 4, 23%10 --> 3, 2%10 ->2
			n = n / 10;// 234/10 --> 23, 23/10 -> 2,2/10 -> 0
			sum = sum + r;// 4 + 3 + 2 = 9
		}
		return sum;
	}

	void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n = sc.nextInt();
		int sum = findDigitSum(n);
		System.out.println("sum of all the digits : " + sum);
		sc.close();
	}

}
