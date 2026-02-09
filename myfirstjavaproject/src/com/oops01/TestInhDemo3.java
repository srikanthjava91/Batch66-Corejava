package com.oops01;

abstract class TestA {
	public static void main(String[] args) {

	}

	abstract void hello1();

}

class TestB extends TestA {
	public static void main(String[] args) {

	}

	@Override
	void hello1() {

	}

}

 class TestC extends TestB {

	@Override
	 void hello1() {
		
	}

}

public class TestInhDemo3 {

	public static void main(String[] args) {
		System.out.println("main method strated ");

	}

}
