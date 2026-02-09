package com.logicalstatements.loops;

import java.util.Scanner;

///WAP to convert Decimal number to Binary number ..? 
public class TestLPDemo14 {

	// 13
	void convertDecimalToBinary(int n) {
//		String str = "";
		int r = 0;//
		int[] arr = new int[10];// 1 0 1 1
		int i = 0;

		while (n != 0) {
			r = n % 2;// 13%2 =1,6%2=0, 3%2=1,1%2= 1
			n = n / 2;// 13/2=6,6/2 =3,3/2=1,1/2=0
//			str = r + str + " ";// 1101
			arr[i] = r;
			i++;
		}

		for (int j = i - 1; j >= 0; j--) {
			System.out.print(arr[j] + " ");
		}

//		return str;
	}

	void main(String[] args) {
		System.out.println("main method started !");
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a number ");
		int n = s.nextInt();
//		String strBinaryValue = convertDecimalToBinary(n);
//		System.out.println("Bianry value of a given number : " + strBinaryValue);
		convertDecimalToBinary(n);
	}
}
