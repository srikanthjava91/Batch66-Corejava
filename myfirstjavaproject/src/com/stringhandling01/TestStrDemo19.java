package com.stringhandling01;

public class TestStrDemo19 {

	public static void main(String[] args) {

		// Returns a string whose value is this string, with all leading and trailing
		// space removed,
		String str = "         Hello           Good         morning             ";
		System.out.println(str);
		System.out.println(str.trim());
		System.out.println(str.replaceAll("\\s", ""));

		String s1 = "Java is simple in Vcube";
		s1 = s1.replace('i', 'e');
		System.out.println(s1);

		String s2 = "Good morning, Have a Great day, Enjoy your day";
		s2 = s2.replace("day", "mornig");
		System.out.println(s2);

		String s3 = "Good afternoon, Have a Great afternoon, Enjoy your lunch";
		s3 = s3.replaceAll("afternoon", "day");
		System.out.println(s3);

		String s4 = "9972677655";
		s4 = s4.replaceAll("\\d(?=\\d{4})", "X");
		System.out.println(s4);

		String s5 = "AMIPC12345A";
		s5 = s5.replaceAll("\\D", "0");
		System.out.println(s5);

	}
}
