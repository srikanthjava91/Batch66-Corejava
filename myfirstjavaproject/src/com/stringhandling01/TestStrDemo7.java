package com.stringhandling01;

import java.util.Scanner;

public class TestStrDemo7 {

	// A =65 a =97
	public static void main(String[] args) {
		System.out.println("main method strated");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String str = sc.next();// Srikanth
		System.out.println(str.codePointAt(6));
		System.out.println(str.codePointAt(2));
		System.out.println(str.codePointBefore(4));

		String str1 = "Java is simple";
		System.out.println(str1.codePointCount(2, 6));//4

	}

}
