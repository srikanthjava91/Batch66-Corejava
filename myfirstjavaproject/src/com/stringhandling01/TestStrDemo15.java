package com.stringhandling01;

public class TestStrDemo15 {

	public static void main(String[] args) {
		String str = "Java is simple";
		char[] str1 = new char[10];
		str.getChars(5, 14, str1, 0);// is simple
		System.out.println(str1);
	}
}
