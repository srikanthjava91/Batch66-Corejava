package com.accessmodifier02;

import com.accessmodifiers01.TestAccessDemo1;

public strictfp class TestAccessDemo3 extends TestAccessDemo1 {

	public strictfp static void main(String[] args) {

		TestAccessDemo1 t1 = new TestAccessDemo1();

//		Protected data members, we can access outside of the packages of subclasses 
//		with sub class object reference only.
		TestAccessDemo3 t3 = new TestAccessDemo3();
		System.out.println(t3.a4);
		System.out.println(t3.name4);
		t3.method4();

		// Accessing the public data members outside of the packages is possible.
		System.out.println(t1.a3);
		System.out.println(t1.name3);
		t1.method3();

		// Accessing the protected data members outside of the packages not possible
		// directly.
//		System.out.println(t1.a4);
//		System.out.println(t1.name4);
//		t1.method4();

		// default data, we cannot access outside of the packages, even though your
		// class public
//		System.out.println(t1.a2);
//		System.out.println(t1.name2);

	}

}
