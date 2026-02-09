package com.stringhandling01;

public class TestStrDemo3 {

	public static void main(String[] args) {

		String str1 = "Srikanth";
		String str2 = "Java";
		str1.concat(str2);
		System.out.println(str1);//Srikanth
		
		String s1 = "Virat";
		String s2 = "Kohli";
		s1 = s1.concat(s2);
		System.out.println(s1);//ViratKohli
		
		String s3 = "Rohit";
		String s4 = "Shrama";
		System.out.println(s3.concat(s4));//RohitSharma
	}
}
