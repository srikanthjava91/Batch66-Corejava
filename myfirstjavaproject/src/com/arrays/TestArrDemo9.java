package com.arrays;

import java.util.Scanner;

public class TestArrDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);

		// step1
		System.out.println("Enter a size : ");
		int size = sc.nextInt();// 5
		String[] names = new String[size];
		sc.nextLine();

		// Step2
		// Read the elements from a console nd storing an array
		System.out.println("Read the elements from a console ");
		for (int i = 0; i < size; i++) {
			names[i] = sc.nextLine();// Srikanth Raju Bhanu Nithin Aditya
		}

		for (int i = 0; i < size; i++) {
			if (names[i].toLowerCase().startsWith("S") | names[i].endsWith("h") | names[i].contains("a")) {
				System.out.print(names[i] + " ");
			}
		}

	}
}
