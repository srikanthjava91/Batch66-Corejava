package com.logicalstatements.loops;

import java.util.Scanner;

//input :10 
//output : 0 1 1 2 3 5 8 13 21 34
public class TestLPDemo8 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number : ");
		int n = sc.nextInt();

		int n1 = 0;
		int n2 = 1;
		int n3 = 0;
		System.out.print(n1 + " " + n2);
		
		for (int i = 1; i < n-1; i++) {
			n3 = n1 + n2;
			System.out.print(" "+ n3 + " ");
			n1 = n2;
			n2 = n3;
		}

		sc.close();
	}
}
