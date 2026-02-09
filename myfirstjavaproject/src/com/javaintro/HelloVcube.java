package com.javaintro;

public class HelloVcube {
	// Native methods do not specify a body
	native void method1();

	public static void main(String[] args) {
		System.out.println("Welcome to Java world in Vcube !!");
		HelloVcube h = new HelloVcube();
		h.method1();
	}
}
