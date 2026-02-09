package com.logicalstatements;

import java.util.Scanner;

//Q) WAP to print Grades based on your marks.
//input is double. 
//output is String.
public class TestLSDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your marks Percentage :");
		double marksP = sc.nextDouble();// 95

		if (marksP > 100 || marksP < 0) {
			System.out.println("Invalid marks Percentage !");
		} else if (marksP >= 90) {
			System.out.println("Grade A");
		} else if (marksP >= 80) {
			System.out.println("Grade B ");
		} else if (marksP >= 70) {
			System.out.println("Garde C");
		} else if (marksP >= 60) {
			System.out.println("Garde D");
		} else if (marksP >= 35) {
			System.out.println("Just Passed");
		} else {
			System.out.println("failed !!");
		}

		sc.close();

	}

}
