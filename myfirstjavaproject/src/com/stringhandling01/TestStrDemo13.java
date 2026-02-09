package com.stringhandling01;

import java.util.Scanner;

public class TestStrDemo13 {

	public static void main(String[] args) {
		System.out.println("main method started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your String : ");
		String str = sc.next();// abc

		byte[] arrBytes = str.getBytes();

		int start = 0;// 0
		int end = arrBytes.length - 1;// 8
		byte temp = 0;

		while (start < end) {
			temp = arrBytes[start];// S
			arrBytes[start] = arrBytes[end];// h
			arrBytes[end] = temp;// S

			start++;
			end--;
		}
		for (byte b : arrBytes) {
			System.out.print((char) b);
		}
	}
}
