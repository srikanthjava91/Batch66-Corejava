
package com.javaintro;

//WAP call the methods in different ways.
//4 static methods 
//4 instance methods 
public class TestDemo4 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		method1();
		System.out.println("main method ended !");
	}

	// static method
//	If we want to call, instance methods in static area, 
//	we must need to create an Object, 
//	By using Object reference variable, we can call instance methods in static area.
	static void method1() {
		TestDemo4 t4 = new TestDemo4();
		t4.method5();
		System.out.println("hello method1");
	}

	static void method2() {
		TestDemo4 t4 = new TestDemo4();
		t4.method6();

		System.out.println("hello method2");
	}

	static void method3() {
		TestDemo4 t4 = new TestDemo4();
		t4.method7();
		System.out.println("hello method3");
	}

	static void method4() {
		TestDemo4 t4 = new TestDemo4();
		t4.method8();
		System.out.println("hello method4");
	}

	// In instance methods, can we call static methods directly..? Yes
	// can we call with the class name ..? Yes

	// if we want to call instance methods in instance area do we need to crate
	// Objects yes or no..? No need to create object for calling instance methods in
	// instance area
	void method5() {
//		method2();
		TestDemo4.method2();
//		method6();
		System.out.println("hello method5");
	}

	void method6() {
		method3();
		System.out.println("hello method6");
	}

	void method7() {
		method4();
		System.out.println("hello method7");
	}

	void method8() {
		System.out.println("hello method8");
	}

}
