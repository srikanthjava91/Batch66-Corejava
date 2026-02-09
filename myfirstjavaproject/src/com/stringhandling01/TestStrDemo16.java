package com.stringhandling01;

public class TestStrDemo16 {

	public static void main(String[] args) {

		String str = "Java";
		String str1 = new String("Java");
		str1 = str1.intern();
//		System.out.println(str == str1);// false

		String s1 = "";
		String s2 = "     ";
		String s3 = null;
		String s4 = new String();

		System.out.println(s1.isBlank());// true
		System.out.println(s2.isBlank());// true
		System.out.println(s4.isBlank());// true
//		System.out.println(s3.isBlank());// NPE

		System.out.println(s1.isEmpty());// true
		System.out.println(s2.isEmpty());// false
		System.out.println(s4.isEmpty());// true
//		System.out.println(s3.isEmpty());//NPE 

	}
}
