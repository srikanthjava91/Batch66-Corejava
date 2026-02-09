package com.logicalstatements;

import java.util.Scanner;

//if 
public class TestLSDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age : ");
		int age = sc.nextInt();// 17

		if (age <= 18) {
			System.out.println("You are not eligible for Driving and Voting");
			System.out.println("Sorry Better luck next time ! ");
		} else {
			System.out.println("You are eligible for Driving and Voting !");
			System.out.println("All the best ");
		}

//		double time = 12.30;
//		if (time < 12.00) {
//			System.out.println("Good morning !!");
//			System.out.println("Have a nice day !");
//		}

		System.out.println("main method ended ");

	}
}
