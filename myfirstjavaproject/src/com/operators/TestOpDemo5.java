package com.operators;

// Relational or Comparison Operators --> Boolean Expression 
//< <= > >= 
//== operator checks content for primitive data types.
//== operator checks addresses of the object for Object data types.
//.equals or .equalsIgnoreCase

public class TestOpDemo5 {

	// from java 25
	void main() {
		System.out.println("main method started ");

		String s = "Srikanth";// SCP : String Constant Pool
		String s1 = "Srikanth";// SCP : String Constant Pool
		System.out.println(s == s1);// true
		String s2 = new String("Srikanth");// Heap memory
		String s3 = new String("Srikanth");
		String s4 = new String("SRIKANTH");
		System.out.println(s1 == s2);// false
		System.out.println(s2 == s3);// false
		
		System.out.println(s1.equals(s2));
		System.out.println(s2.equals(s3));
		System.out.println(s3.equals(s4));

		System.out.println("************primitive****");
		int a = 10;
		int b = 1000;
		int c = 100;
		int d = 10;

		char c1 = 'C';// 67
		char c2 = 'B';// 66

		System.out.println(a < b);// true
		System.out.println(b < c);// false
		System.out.println(a <= b);// true
		System.out.println(a < d);// false

		System.out.println(a >= a);// true
		System.out.println(b > c);// true

		System.out.println(a == d);// true
		System.out.println(a != d);// false
		System.out.println(c1 == c2);// false
		System.out.println(c1 > c2);

	}

}
