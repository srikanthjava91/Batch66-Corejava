package com.oops01;

class Person {
	int j = 20;

	public static void main(String[] args) {
		System.out.println("In Person class ");
	}

	void method1() {
		System.out.println("method1 called !!");
	}
}

public class Student extends Person {

	int i = 10;
	public static void main(String[] args) {
		System.out.println("In Student class ");

		Student s = new Student();
		System.out.println(s.i);
		s.method2();
		System.out.println(s.j);
		s.method1();

	}

	void method2() {
		System.out.println("method2 called !!");
	}
}
