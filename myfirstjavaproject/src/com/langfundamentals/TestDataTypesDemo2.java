package com.langfundamentals;

import java.math.BigDecimal;
import java.math.BigInteger;

class Dog {
	String dogName;

	Dog(String name) {
		dogName = name;
	}

}

class Car {

}

public class TestDataTypesDemo2 {

//	 Pre-defined Object Data Types
	String name = "Srikanth Java";// String Literals
	String name1 = new String("Vcube Java");// String Object

	String str = new String();

//	TestDataTypesDemo2 t2 = new TestDataTypesDemo2();

	BigInteger bi3 = new BigInteger("100");
	BigInteger bi4 = new BigInteger("10");

	BigInteger bi = new BigInteger("10087654312569867524312345637485765354232365758765354");
	BigInteger bi1 = new BigInteger("10087654312569867524312345637485765354232365758765354");

	BigDecimal bd = new BigDecimal(2147483647);
	BigDecimal bd1 = new BigDecimal(2147483648L);

	StringBuffer sb = new StringBuffer("Hello Guys, Good morning ");
	StringBuilder sb1 = new StringBuilder("Good morning");

	// Pre-defined Wrapper Object Data Types
	Integer in = 10; // Primitive to Wrapper --> Auto-Boxing
	Short sh = 100;
	Float fl = 10.5F;
	Character ch = 'A';

	int in1 = in;// Wrapper to Primitive - Auto-Unboxing

	// User-defined Object Data types
//	Dog d1 = "Puppy";
	Dog d = new Dog("Puppy");

	Car c;

	public static void main(String[] args) {
		System.out.println("main method started !");

		TestDataTypesDemo2 td = new TestDataTypesDemo2();

		String s = "100";
		int a = Integer.parseInt(s);
		System.out.println(a + 500);//100500

		// Arithmetic Operations
		// The operator + is undefined for the argument type(s) java.math.BigInteger,
		// java.math.BigInteger
//		System.out.println(td.bi3 + td.bi4);//

		// Addition
		System.out.println("Addition of Two BI's ");
		System.out.println(td.bi3.add(td.bi4));
		System.out.println(td.bi.add(td.bi1));
		System.out.println(td.bi.multiply(td.bi1));
		System.out.println(td.bi3.divide(td.bi4));

		// Accessing the Object Data
		System.out.println(td.name);// null
		System.out.println(td.name1);// null
		System.out.println(td.bi);// 0 null

		System.out.println(td.bd1);// 0 null
		System.out.println(td.bd);// 0 null

		System.out.println(td.sb);// null
		System.out.println(td.sb1);// null
//
//		// Accessing Wrapper Data Types
		System.out.println(td.in);// 0
		System.out.println(td.sh);// 0
		System.out.println(td.fl);// 0.0
		System.out.println(td.ch);//
//
//		// Accessing user-defined Data Types
		System.out.println(td.d.dogName);// puppy
//		System.out.println(td.c);// not sure

	}

}
