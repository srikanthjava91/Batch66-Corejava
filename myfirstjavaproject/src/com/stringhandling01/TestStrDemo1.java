package com.stringhandling01;

public class TestStrDemo1 {

	public static void main(String[] args) {
		String s1 = "Srikanth"; // String Literals | SCP -> String constant Pool | 1 object
		String s2 = new String("Java");// String with new keyword | Heap area & SCP | 2 objects
		String s3 = "Java"; // 0 objects
		String s4 = "Srikanth";// 0 object
		String s5 = new String("Java");// 1 object

		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s4);
		System.out.println(s5);

		String s6 = new String("Vcube");// 2 objects
		String s7 = new String("Vcube");// 1 object
		String s8 = "Vcube"; // 0 objects
		
		System.out.println(s6);
		System.out.println(s7);
		System.out.println(s8);
	}
}
