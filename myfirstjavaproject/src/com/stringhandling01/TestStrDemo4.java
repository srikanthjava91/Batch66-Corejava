package com.stringhandling01;

public class TestStrDemo4 {

	public static void main(String[] args) {

		System.out.println("main method strated ");
		TestStrDemo4 t1 = new TestStrDemo4();
		System.out.println(t1);// Address of the Object -- 1dbd16a6

		String s1 = new String();
		System.out.println(s1);// empty char sequence

		int[] numbers = { 1, 2, 3, 4, 5 };
		System.out.println(numbers);// Address Array Object

		char[] ch = { 'A', 'B', 'C' };
		System.out.println(ch);// ABC -->

		int i1 = 0x1dbd16a6;
		System.out.println(i1);
		System.out.println(t1.hashCode());//

		String s2 = new String("AB");//
		System.out.println(s1.hashCode());//
		System.out.println(s2.hashCode());//

		System.out.println("main method ended ");

	}

}
