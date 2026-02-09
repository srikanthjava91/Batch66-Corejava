package com.oops.abstraction;

public abstract class TestAbs implements TestIn4 {
	
	
	//Constructor 
	TestAbs(){
		System.out.println("Hello test A");
	}
	
	//abstract 
	abstract void welcome();

	//normal method or concrete method
	String hello() {
		return "Hello world";
	}

	@Override
	public void method1() {
		// TODO Auto-generated method stub

	}

	@Override
	public void method2() {
		// TODO Auto-generated method stub

	}

	@Override
	public void method3() {
		// TODO Auto-generated method stub

	}

	@Override
	public void method4() {
		// TODO Auto-generated method stub

	}

	@Override
	public void method5() {
		// TODO Auto-generated method stub

	}
}
