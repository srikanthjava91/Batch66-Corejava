package com.innerclasses;

//static Inner classes 
public class TestOuter1 {
	private static String msg = "Hello from Static Nested Class";

	static class Nested {
		void display() {
			System.out.println(msg); // Only static members of outer class are accessible
		}
	}

	public static void main(String[] args) {
		System.out.println("main method strated ");
		TestOuter1.Nested nested = new TestOuter1.Nested(); // No outer object needed
		nested.display();
	}
}
