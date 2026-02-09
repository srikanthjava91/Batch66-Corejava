package com.oops01;

class TestC1 {
	TestC1() {
		System.out.println("no arg constructor called from TestC1");
	}
}

class TestC2 {
	TestC2() {
		System.out.println("no arg constructor called from TestC2");
	}

}

class TestC3 extends TestC2 {

	TestC3() {
		super();
		System.out.println("no arg constructor called from TestC3");
	}

}

public class TestInhDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started !");
		TestC3 t3 = new TestC3();
	}
}
