package com.stringhandling01;

import java.util.Scanner;

public class TestStrDemo14 {

	public static void main(String[] args) {

		System.out.println("main method started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your String : ");
		String str = sc.next();//

		char[] ch = str.toCharArray();// Java --> j a v a --> 4

		for (int i = ch.length - 1; i >= 0; i--) {
			System.out.print(ch[i]);
		}
	}
}
