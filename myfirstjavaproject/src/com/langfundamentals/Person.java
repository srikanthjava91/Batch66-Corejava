package com.langfundamentals;

public class Person {

	int pid;
	String pname;

	Person(int pid, String pname) {
		System.out.println("Hello P Constructor !!");
		this();
	}

	public Person() {
		System.out.println("no args called !!");
	}

	public static void main(String[] args) {
		System.out.println("Hello main");
		Person p1 = new Person(1, "Sri");
	}
}
