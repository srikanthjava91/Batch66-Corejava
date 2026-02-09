package com.langfundamentals;

public class TestLiteralsDemo4 {

	public static void main(String[] args) {

		char c1 = 'M';// Single quote
//		char c2 = "Male";// Type mismatch: cannot convert from String to char
//		char c3 = 'Male';//Invalid character constant

		char c4 = 7889;// 0 to 65535 //ASCII code char values
		char c5 = 65;

		// Uni-code character values
		char c6 = '\uface';
		char c7 = '\u0021';
		char c8 = '\u00fa';

		System.out.println(c1);
		System.out.println(c4);
		System.out.println(c5);

		System.out.println(c6);
		System.out.println(c7);
		System.out.println(c8);

	}

}
