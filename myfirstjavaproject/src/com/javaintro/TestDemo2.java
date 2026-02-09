package com.javaintro;

public class TestDemo2 {

	void method1() {
		System.out.println("method1 called ");
	}

	void method2() {
		System.out.println("method2 called ");
	}

	public static void main(String[] args) {
		System.out.println("main");
		TestDemo2 t2 = new TestDemo2();
		t2.method1();
		t2.method1();
		t2.method1();
		t2.method1();
		t2.method1();
		t2.method1();
		t2.method2();
	}

}
