package com.logicalstatements.loops;

import java.util.Scanner;

//"sum of their digits each raised to the power of number length.
//WAP to find the given number is Armstrong or not ..?
//input is number -> 153 
//ouput is boolean -> true 

//ex: 
//input  : 456 
//output : false 
public class TestLPDemo13 {

	boolean isArmstrong(int n) {
		boolean status = false;
		int r = 0;
		int sumP = 0;// 27 152 153
		int temp = n;

		String str = Integer.toString(n);// 153(i) -> 153(S)
		int digitLength = str.length();

		while (n != 0) {
			r = n % 10;// 153%10=3,15%10=5,1%10=1
			n = n / 10;// 153/10=15,15/10=1,1/10 =0
//			sumP = sumP + r * r * r * r;// 0+27+125 +1
			sumP = sumP + (int) Math.pow(r, digitLength);
		}

		if (sumP == temp) {
			status = true;
		}

		return status;
	}

	void main(String[] args) {
		System.out.println("main method started !");

		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number ");
		int n = s.nextInt();
		boolean isArmStr = isArmstrong(n);
		if (isArmStr) {
			System.out.println("The Given number is Armstrong number !!");
		} else {
			System.out.println("The Given number is not an Armstrong number !!");
		}
	}
}
