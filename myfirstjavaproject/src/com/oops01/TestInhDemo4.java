package com.oops01;

class Test1 {
	int a = 101;

	void method1() {
		System.out.println("Hello method1 from test1");
	}
}

class Test2 extends Test1 {
//	int a = 102;

	void method2() {
		System.out.println("Hello method2 from test2");
	}
}

class Test3 extends Test2 {
	int c = 103;

	void method3() {
		System.out.println("Hello method3 from test3");
	}
}

class Test4 extends Test3{
	int d = 104;

	void method4() {
		System.out.println("Hello method4 from test4");
	}
}

public class TestInhDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started from TestInhDemo4");

//		Test1 t1 = new Test1();
//		System.out.println(t1.a);
//		t1.method1();

		Test4 t3 = new Test4();
		System.out.println(t3.a);
		System.out.println(t3.c);
		System.out.println(t3.d);
		t3.method1();
		t3.method2();
		t3.method3();
		t3.method4();

	}

}
