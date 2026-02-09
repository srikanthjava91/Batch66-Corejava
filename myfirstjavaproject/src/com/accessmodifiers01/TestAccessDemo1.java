package com.accessmodifiers01;

strictfp interface Hello {

}

public class TestAccessDemo1 {

//	private TestAccessDemo1() {
//		System.out.println("no arg constructor called !!");
//	}

	// default no arg constructor
//	public TestAccessDemo1() {
//		System.out.println("no arg constructor called !!");
//	}

	static {
		System.out.println("static block ");
	}

	{
		System.out.println("instance block ");
	}

	// protected data members
	protected int a4 = 1;
	protected String name4 = "Rahul";

	protected void method4() {
		System.out.println("methdo4 called !!");
	}

	// public data members
	public int a3 = 45;
	public String name3 = "Rohit";

	public void method3() {
		System.out.println("method3 called !!");
	}

	// default data members
	int a2 = 18;
	String name2 = "Kohli";

	void method2() {
		System.out.println("method2 called ");
	}

	// private data members (variable + methods )
	private int a1 = 10;
	private String name1 = "Sachin";

	private void method1() {
		System.out.println("Hello method1 ");
	}

	public static void main(String[] args) {
		System.out.println("main method strated from Test Access demo1");

		// Accessing private data within the class
		TestAccessDemo1 t1 = new TestAccessDemo1();
		System.out.println(t1.a1);
		System.out.println(t1.name1);
		t1.method1();

		// Accessing default data members within the class
		System.out.println(t1.a2);
		System.out.println(t1.name2);
		t1.method2();

		// Accessing the public data members within the class
		System.out.println(t1.a3);
		System.out.println(t1.name3);
		t1.method3();

		// Accessing the protected data members within the class
		System.out.println(t1.a4);
		System.out.println(t1.name4);
		t1.method4();
	}

	strictfp protected class TestIn1 {

	}

	protected interface Hello1 {

	}
}
