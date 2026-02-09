package com.innerclasses;

interface In1 {
	void method1();
}

class Test1 {
	void method2() {
		System.out.println("method2 called from Test1");
	}
}

public class TestOuter3 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Test1 t1 = new Test1() {
			@Override
			void method2() {
				System.out.println("method2 called from Test2");
			}
		};
		t1.method2();
		

		In1 i = new In1() {
			@Override
			public void method1() {
				System.out.println("method1 called !!");
			}
		};

		i.method1();

	}

}
