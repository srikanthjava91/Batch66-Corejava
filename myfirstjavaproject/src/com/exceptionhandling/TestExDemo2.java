package com.exceptionhandling;

public class TestExDemo2 {

	public static void main(String[] args) {
		System.out.println("main method strated ");

		try {
			System.out.println("in try !!");
			System.out.println(10 / 0);

		} catch (Exception e) {
			System.err.println("in catch !! " + e.getMessage());
		}

		System.out.println("main method ended ");
	}

}
