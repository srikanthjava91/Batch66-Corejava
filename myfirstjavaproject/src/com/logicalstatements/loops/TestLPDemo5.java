package com.logicalstatements.loops;

import java.util.Scanner;

// WAP to print math table..? 
// input 9 & 20 

//output 
// 9 X 1 = 9 
//9 X 2  = 18 
//9 X 3 = 27 
//-------
//-------
//9 X 20 = 180 

public class TestLPDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number ");
		int a = sc.nextInt();
		System.out.println("Enter a number up to where you want to print ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			System.out.println(a + " X " + i + " = " + (a * i));
		}
	}
}
