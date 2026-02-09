package com.stringhandling01;

public class TestStrDemo8 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		String s1 = "Abc";// 65
		String s2 = "abc";// 97
		System.out.println(s1.compareTo(s2));

		String str = "Advaith";// 100
		String str1 = "Abhigna";// 98
		System.out.println(str.compareTo(str1));

		String s3 = "Srikanth";// 106
		String s4 = "srinivas";// 110
		System.out.println(s3.compareTo(s4));
		System.out.println(s3.codePointAt(3));
		System.out.println(s4.codePointAt(3));
		System.out.println(s3.compareToIgnoreCase(s4)); // -4

		String s5 = "Java";
		String s6 = "Java is simple";
		System.out.println(s5.compareTo(s6));

	}

}
