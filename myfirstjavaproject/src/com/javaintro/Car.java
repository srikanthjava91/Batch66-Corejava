package com.javaintro;

public class Car {

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called !");
	}

	// 4)objects inside the methods
//	void show() {
//		Car c = new Car();
//	}

	public static void main(String[] args) {
		System.out.println("main method started ");
		Car c1 = new Car();
		System.out.println(c1);// Address of the Object
		System.out.println("Hello Good evening !");
//		c1.show();

		// 1) Nullifying the objects
//		c1 = null;

		Car c2 = new Car();
		System.out.println(c2);

		// 2)Anonymous objects
		new Car();

		// 3) Re-assigining the objects
//		c1 = c2;

		System.gc();
		System.out.println("main method ended ");
	}

}
