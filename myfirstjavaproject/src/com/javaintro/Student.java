package com.javaintro;

public class Student {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("main method started ");
		System.out.println("Good evening !");

		System.out.println(Class.forName("com.javaintro.HelloVcube"));
		System.out.println(Class.forName("java.lang.System"));
		Class.forName("com.mysql.cj.jdbc.Driver");

		System.out.println("main method ended ");
	}
}
