package com.langfundamentals.methods;

public class TypesOfMethodsDemo8 {

	public static void main(String[] args) {
		System.out.println(method1());
		System.out.println(method2());
		System.out.println(getInfo());
		System.out.println(getInfo1());

	}

	static double method1() {
		return 100;
	}

	static float method2() {
		return (float) 100.5;
	}

	static char getInfo() {
		int a = 100;
		return (char) a;
	}

	static int getInfo1() {
		char a = 65;
		return a;
	}

}
