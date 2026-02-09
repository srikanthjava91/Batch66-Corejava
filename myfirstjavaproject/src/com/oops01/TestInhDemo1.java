package com.oops01;

public class TestInhDemo1 implements Cloneable {

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called !");
	}

	public static void main(String[] args) throws CloneNotSupportedException {
		TestInhDemo1 t1 = new TestInhDemo1();
		TestInhDemo1 t2 = (TestInhDemo1) t1.clone();
		System.out.println(t1);// 1dbd16a6
		System.out.println(t2);// 7ad041f3
		int at1 = 0x1dbd16a6;
		int at2 = 0x7ad041f3;
		System.out.println(t1.equals(t2));// false
		System.out.println(at1);
		System.out.println(at2);

		TestInhDemo1 t3 = new TestInhDemo1();
		TestInhDemo1 t4 = new TestInhDemo1();
		t4 = t3;
		System.gc();
		System.out.println(t3.equals(t4));// true

		System.out.println(t1.getClass());// class com.oops01.TestInhDemo1

		System.out.println(t1.hashCode());// unique calue
		System.out.println(t2.hashCode());
		System.out.println(t3.hashCode());
		System.out.println(t4.hashCode());

	}

}
