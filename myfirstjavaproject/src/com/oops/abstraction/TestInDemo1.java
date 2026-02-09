package com.oops.abstraction;

interface In1 {
	void method1();

	void method2();
	
	default void method4() {
		System.out.println("Hello default !!");
	}

}

interface In2 {
	void method2();

	void method3();
	
//	default void method4() {
//		System.out.println("Hello default !!");
//	}

}

interface In3 extends In2, In1 {

}

class TestInimpl implements In3 {

	@Override
	public void method1() {
		System.out.println("method1 called ");
	}

	@Override
	public void method2() {
		System.out.println("method2 called ");
	}

	@Override
	public void method3() {
		System.out.println("method3 called ");
	}

}

public class TestInDemo1 {

	public static void main(String[] args) {
		System.out.println("mian method started ");
		In3 t1 = new TestInimpl();
		t1.method1();
		t1.method2();
		t1.method3();
		t1.method4();
	}

}
