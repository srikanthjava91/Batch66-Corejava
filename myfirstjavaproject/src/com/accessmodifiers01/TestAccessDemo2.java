package com.accessmodifiers01;

public class TestAccessDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started from TestAccessDemo2");

		TestAccessDemo1 t1 = new TestAccessDemo1();

		// Access default data members within the package also, when the data members
		// are default
		System.out.println(t1.a2);
		System.out.println(t1.name2);
		t1.method2();

		// Accessing the protected data members within the package
		System.out.println(t1.a4);
		System.out.println(t1.name4);
		t1.method4();

		// Accessing the public data members outside of the class
		System.out.println(t1.a3);
		System.out.println(t1.name3);
		t1.method3();

		// Whenever the constructor is private, we cannot create objects of your class
		// from outside of the classes.
//		TestAccessDemo1 t1 = new TestAccessDemo1();

//		 Whenever the data is private, we cannot access outside of the classes.
//		System.out.println(t1.a1);
//		System.out.println(t1.name1);
//		t1.method1();

	}
}
