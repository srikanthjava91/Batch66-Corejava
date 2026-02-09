package com.stringhandling01;

import java.util.Scanner;

public class TestStrDemo22 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String ");
		String str = sc.nextLine();// abbccc

		int[] arr = new int[127];// 0 to 126

		for (int i = 0; i < str.length(); i++) {
			arr[str.charAt(i)] = arr[str.charAt(i)] + 1;
		}

		int max = -1;
		char c = ' ';

		for (int i = 0; i < str.length(); i++) {

			if (max < arr[str.charAt(i)]) {
				max = arr[str.charAt(i)];
				c = str.charAt(i);
			}
		}

		System.out.println("Max Occrences from a Given String is : " + c);
		System.out.println("Max value is: " + max);

	}

}
