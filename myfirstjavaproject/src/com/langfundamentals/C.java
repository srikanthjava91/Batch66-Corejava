package com.langfundamentals;

class C {
	C() {
		System.out.println("no-arg");
	}

	C(int x) {
		System.out.println("int arg");
		this();
	}

	public static void main(String[] args) {
		System.out.println("main ");
		new C(1);
	}
}
