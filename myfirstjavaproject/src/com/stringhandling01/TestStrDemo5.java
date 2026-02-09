package com.stringhandling01;

public class TestStrDemo5 {

	public static void main(String[] args) {

		TestStrDemo5 t1 = new TestStrDemo5();
		TestStrDemo5 t2 = new TestStrDemo5();
		System.out.println(t1.hashCode());
		System.out.println(t2.hashCode());
		System.out.println(t1 == t2);// false
		System.out.println(t1.equals(t2));

		String s1 = new String("Srikanth");
		String s2 = new String("Srikanth");

		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(System.identityHashCode(s1));
		System.out.println(System.identityHashCode(s2));
		System.out.println(s1 == s2);
		System.out.println(s1.equals(s2));
	}

}
