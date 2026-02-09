package com.logicalstatements;

import java.util.Scanner;

//WAP to Print a Cricketer name based on his jersey number.
public class TestLSDemo6 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Jersey number : ");
		int jno = sc.nextInt();

		switch (jno) {
		case 7:
			System.out.println("MS Dhoni");
			System.out.println("Thala for a reason");
			break;
		case 18:
			System.out.println("Virat Kohli");
			System.out.println("King kohli ");
			break;
		case 45:
			System.out.println("Rohit Sharma");
			break;
		case 8:
			System.out.println("Jaddu");
			break;
		case 72:
			System.out.println("Tialk varma");
			break;
		case 4:
			System.out.println("Abhishek Sharma");
			break;
		default:
			System.out.println("Unknown Player");
		}

	}
}
