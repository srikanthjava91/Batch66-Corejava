package com.langfundamentals.constructors;

public class Customer {

	int cid;
	String cname;
	int age;

	public Customer(int cid, String cname, int age) {
		System.out.println("Three arg constructor called ");
		this.cid = cid;
		this.cname = cname;
		this.age = age;
	}

	Customer() {
		this("Unknown");// Calling one arg String constructor
		System.out.println("No arg constructor !");
	}

	Customer(int cid) {
		System.out.println("one arg constructor with int ");
	}

	Customer(int age, String cname) {
		this(101, cname, age);
		System.out.println("Two arg constructor with int, String ");
	}

	Customer(String cname) {
		this(27, cname);
		System.out.println("one arg constructor with String ");
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
//		Customer c1 = new Customer();
//		c1.show();

		Customer c2 = new Customer(22, "Chandu");
		c2.show();

		Customer c3 = new Customer(102, "Ganesh", 21);
		c3.show();

	}

	void show() {
		System.out.println("************************");
		System.out.println("Customer ID : " + cid);
		System.out.println("Customer Name : " + cname);
		System.out.println("Cutomer Age : " + age);
	}
}
