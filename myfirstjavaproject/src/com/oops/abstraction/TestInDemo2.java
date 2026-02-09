package com.oops.abstraction;

public class TestInDemo2 {

	public static void main(String[] args) {

//		Cannot instantiate the type TestAbs
//		TestAbs t = new TestAbs(); //..?

		TestIn4 t1 = new TestIn4Impl1();
		t1.method1();
		t1.method2();
		t1.method3();
		t1.method4();
		t1.method5();

		TestAbs t2 = new TestIn4Impl2();
		t2.method1();
		t2.method2();
		t2.method3();

		TestAbs t3 = new TestIn4Impl3();
		t3.method3();
		t3.method4();
		t3.method5();
		System.out.println(t3.hello());
	}
}
