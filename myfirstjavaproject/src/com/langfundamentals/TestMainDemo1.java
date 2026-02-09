package com.langfundamentals;

import static java.lang.System.out;

public class TestMainDemo1 {

	int a;
	String name1;

	TestMainDemo1() {

	}

	TestMainDemo1(int a, String name1) {
		int a1 =10;
//		this();
	}

	static String name = "JavaVcube";

	void main() {
		out.println("Hello main method strated !!");
		out.println(TestMainDemo1.name.length());// Srikanth

		// for-each loop or enhanced for loop
//		for (String name : args) {
//			out.println(name);
//		}
	}
}
