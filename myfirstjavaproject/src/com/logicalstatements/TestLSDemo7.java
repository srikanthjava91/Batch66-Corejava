package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo7 {

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Jersey number : ");
		int jno = sc.nextInt();

		switch (jno) {
		case 7 -> 
			{
				System.out.println("Dhoni");
				System.out.println("Thala ");
			}
		case 1 -> System.out.println("K L rahul");
		case 45 -> System.out.println("Rohit");
		case 18 -> System.out.println("Virat ");
		default -> System.out.println("unknown");

		}

	}

}
