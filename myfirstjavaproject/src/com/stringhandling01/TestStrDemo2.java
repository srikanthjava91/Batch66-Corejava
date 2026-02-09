package com.stringhandling01;

public class TestStrDemo2 {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize called !!");
	}

	public static void main(String[] args) {

		String city1 = "Hyderabad";
		String city2 = "Hyderabad";
		String city3 = "Hyderabad";

		System.out.println(city1);
		System.out.println(city2);
		System.out.println(city3);

		city1 = "Banglore";

		System.out.println(city1);
		System.out.println(city2);
		System.out.println(city3);

		String s1 = new String("J2SE");
		String s2 = new String("J2EE");
		String s3 = new String("");
		s3 = s2;

	}

}
