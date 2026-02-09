package com.innerclasses;

//Method inside Inner classes
public class TestOuter2 {
	int num = 10;

	void method1() {

		class LocalInner {
			void print() {
				System.out.println("Value: " + num);
			}
		}

		LocalInner local = new LocalInner();
		local.print();

	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		TestOuter2 t2 = new TestOuter2();
		t2.method1();

	}
}
