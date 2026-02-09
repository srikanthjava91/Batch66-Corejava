package com.operators;

//(condition)?statement1 :statement2
public class TestOpDemo9 {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;
		int max = 0;
		max = (a > b) ? a : b;
		System.out.println(max);
		
		String s1 = "Srikanth";
		String s2 = "Java";
		String max1 = (s1.length() >s2.length())?s1:s2;
		System.out.println(max1);

	}

}
