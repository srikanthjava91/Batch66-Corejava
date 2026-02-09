package com.oops01;

class TestIn1 {
	int a = 10;
	int b = 20;

}

class TestIn2 extends TestIn1 {

}

class TestIn3 extends TestIn1 {

}

public class TestInhDemo5 {

	public static void main(String[] args) {
		System.out.println("main method staretd ");

		TestIn2 i2 = new TestIn2();
		TestIn3 i3 = new TestIn3();

		System.out.println(i2.a);
		System.out.println(i2.b);
		System.out.println(i3.a);
		System.out.println(i3.b);

	}

}
