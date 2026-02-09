package com.innerclasses;

public class TestDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started from Outer !!");

//		new TestDemo1().new TestNestedDemo1().hello();

		TestDemo1 t = new TestDemo1();
		TestDemo1.TestNestedDemo1 t1 = t.new TestNestedDemo1();
		t1.hello();

//		TestDemo1.TestNestedDemo1 t1 = new TestDemo1().new TestNestedDemo1();
//		t1.hello();

		System.out.println("main method ended from Outer!!");
	}

	void show() {
		System.out.println("show called from Outer ");
	}

	class TestNestedDemo1 {

		void hello() {
			System.out.println("Hello Netsetd class method");
		}

		public static void main(String[] args) {
			System.out.println("main method straed from Nested");

			TestDemo1 t1 = new TestDemo1();
			t1.show();
			
			System.out.println("main method straed from Nested");
		}
	}

}
