package com.exceptionhandling;

public class TestExDemo3 {

	public static void main(String[] args) {

		System.out.println("main method strated ");
		String s = "Sriaknth";
		System.out.println(s.length());// 8

		String s1 = "null";
		System.out.println(s1.length());// 4

		try {
			String s2 = null;
			System.out.println(s2.length());// null dot Anything or any operation is NPE
		} catch (Exception ne) {
			System.err.println(ne.getMessage());
		}
//		No exception of type Object can be thrown; 
//		an exception type must be a subclass of Throwable

		System.out.println("main method ended ");
		System.out.println("main method ended ");
		System.out.println("main method ended ");

	}
}
