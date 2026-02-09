package com.langfundamentals;

//Type of variables Demo1 
public class Student {

	// primitive + instance data
	int studentId1 = 1;
	// Object type + instance data
	String studentName = "Rahul";
	String city = "Hyderabad";

	// static data
	// primitive + static
	static int orgId = 555;
	// Object type + static
	static String orgName = "Vcube";
	static String orgbranch = "Vcube JNTU";

	// Generic behavior
	// 24hrs --> 6hrs --> 18hrs enjoy like anything
	static void read() {
		System.out.println("Students must read and practice everyday 4 hrs");
	}

	// Specific behavior
	void dancer() {
		System.out.println("Some students can dance !!");
	}

	void main() {
		System.out.println("main method from Student class !");

		// primitive + local
		int midMarks = 90;
		System.out.println(midMarks);
		int orgId = 666;
		String orgName = "VSS";

		// Accessing instance data by using object reference variable.
		System.out.println("accessing instance data *************");
		Student t1 = new Student();
		System.out.println(t1.studentId1);
		System.out.println(t1.studentName);
		read();
		t1.dancer();

		// we cannot access instance data by using class name, we must need touse object
		// referece variable
//		System.out.println(Student.studentId1);

		System.out.println("Accessing static data *************");
		// Accessing static data directly if it is in a same class
		System.out.println(orgId);// 555 --> 666
		System.out.println(orgName);// Vcube ---> VSS

		// static data we can also access through class name if it is in same class or
		// in a different class also.
		System.out.println(Student.orgId);// 555
		System.out.println(Student.orgName);// Vcube

		Student s2 = null;

		// static data we can also access through object reference variable.
		// Warning :The static field Student.orgId should be accessed in a static way
		System.out.println(s2.orgId);// 555
		System.out.println(s2.orgName);// Vcube
		System.out.println(s2.orgbranch);// Vcube JNTU
//		System.out.println(s2.city);// NPE : NullPointerException : null.any operation is NPE

	}

}
