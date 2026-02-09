package com.stringhandling01;

public class TestStrDemo12 {

	public static void main(String[] args) {

		String str = "Java is simple in  ";
		System.out.println(str.indexOf('i'));// 5
//		System.out.println(str.indexOf('i', str.indexOf('i') + 1));// 5
//		System.out.println(str.indexOf('i', str.indexOf('i', str.indexOf('i') + 1) + 1));
//		System.out.println(str.indexOf('i', str.indexOf('i', str.indexOf('i', str.indexOf('i') + 1) + 1) + 1));

		System.out.println(str.indexOf("in"));// 15
		System.out.println(str.lastIndexOf("i"));// 15

	}

}
