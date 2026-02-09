package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo10 {

	void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a Day ");
		int day = sc.nextInt();
		System.out.println(getDayInfo(day));
		sc.close();
	}

	String getDayInfo(int day) {

		return switch (day) {
		case 1, 7 -> "Sunday || Saturday's are always HappyDay";
		case 2 -> "Lazy day, Because it's Monday ! ";
		case 6 -> "Fridays are always Funday !!";
		case 3, 4, 5 -> "Boring days";
		default -> "Invalid";
		};
	}
}
