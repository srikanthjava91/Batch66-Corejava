package com.langfundamentals;

class A {
	A() {
		System.out.println("no-arg");
	}

	A(int x) {
		System.out.println("start");
		this(); // ✅ compiles & runs in Java 25
	}

	public static void main(String[] args) {
		new A(1);
	}
}
