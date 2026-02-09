package com.oops01;

public class TestMOLDemo3 {

	public static void main(String[] args) {
		TestMOLDemo3 t = new TestMOLDemo3();
		t.hello("Vcube");
		t.hello(t);

	}

	void hello(String str1) {
		System.out.println("Hello1 :" + str1);
	}

	void hello(Object str2) {
		System.out.println("Hello2 :" + str2);
	}

}
