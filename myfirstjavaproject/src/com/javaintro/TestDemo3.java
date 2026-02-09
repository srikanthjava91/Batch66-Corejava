package com.javaintro;

class Student2 {
	Student2 s;

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called ");
	}
}

public class TestDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		Student2 s1 = new Student2();
		Student2 s2 = new Student2();

		System.out.println(s1);
		System.out.println(s2);

		s1.s = s2;
		s2.s = s1;

		System.out.println(s1.s);
		System.out.println(s2.s);

		s1 = null;
		s2 = null;

		System.gc();

		System.out.println("main method ended ");

	}

}
