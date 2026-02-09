package com.langfundamentals.constructors;

public class Student {

	int sid;
	String sname;
	long sphone;

	// Parameterized constructor
	Student(int sid, String sname, long sphone) {
		System.out.println("Parameterized Constructor called!");
		this.sid = sid;
		this.sname = sname;
		this.sphone = sphone;
	}

	// No arg Constructor
	Student() {
		System.out.println("No arg Constructor Called ");
		sid = 1;
		sname = "unknown";
		sphone = 0;
	}

	public static void main(String[] args) {
		System.out.println("main method started from Student !");

		Student s1 = new Student();
		s1.show();

		Student s2 = new Student();
		s2.sid = 4;
		s2.sname = "Abhishek";
		s2.sphone = 9999999999L;
		s2.show();

		Student s3 = new Student(72, "Tilak Varma", 8888888888L);
		s3.show();

	}

	void show() {
		System.out.println("**************************");
		System.out.println("Student ID : " + sid);
		System.out.println("Student Name : " + sname);
		System.out.println("Student phone : " + sphone);

	}
}
