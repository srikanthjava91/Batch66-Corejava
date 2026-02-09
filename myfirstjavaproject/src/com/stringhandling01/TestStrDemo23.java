package com.stringhandling01;

public class TestStrDemo23 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		String s = "Srikanth";
		String s1 = "Java";
		s.concat(s1);
		System.out.println(s);// Srikanth

		// Type mismatch: cannot convert from String to StringBuffer
//		StringBuffer sb = "Java";
		// Type mismatch: cannot convert from String to BigInteger
//		BigInteger bi = "10";
//		System.out.println(sb);//

		StringBuffer sb = new StringBuffer("Srikanth");
		StringBuffer sb1 = new StringBuffer("Java");
		sb.append(sb1);
		System.out.println(sb);

		System.out.println("main method ended ");

	}

}
