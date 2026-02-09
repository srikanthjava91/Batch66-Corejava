package com.stringhandling01;

public class TestStrDemo9 {

	public static void main(String[] args) {

		String s1 = "Srikanth";
		String s2 = "Java";
		int i = 100;
		System.out.println(s1 + s2 + i);// SrikanthJava

		String s3 = "Vcube";
		String s4 = "SOftware SOlutions";
		System.out.println(s3.concat(s4));// VcubeSoftware Solution

		String s5 = new String();
		String s6 = "Java";
		System.out.println(s5.concat(s6));
	}
}
