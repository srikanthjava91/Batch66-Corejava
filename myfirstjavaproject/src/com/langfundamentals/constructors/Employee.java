package com.langfundamentals.constructors;

public class Employee {

	int eid;
	String ename;
	int eage;
	long ePhone;

	// no arg constructor !
	Employee() {
		System.out.println("no arg constructor called !");
		eid = 101;
		ename = "Unknown";
		eage = 22;
		ePhone = 7777777777L;
	}

	void show() {
		System.out.println("Employee ID : " + eid);
		System.out.println("Employee Name : " + ename);
		System.out.println("Employee Age  : " + eage);
		System.out.println("Employee Phone : " + ePhone);
	}

	public static void main(String[] args) {
		System.out.println("main method started ");

		System.out.println("Object3 Info ************");
		// with no arg : The blow object is created with the help of no arg constructor
		// without no arg : The below Object is created with the help of default
		// constructor
		Employee e3 = new Employee();
		e3.show();

		System.out.println("Object2 Info ************");
		// with no arg : The blow object is created with the help of no arg constructor
		// without no arg : The below Object is created with the help of default
		// constructor
		Employee e2 = new Employee();
		e2.show();

		System.out.println("Object1 Info ************");
		// with no arg : The blow object is created with the help of no arg constructor
		// without no arg : The below Object is created with the help of default
		// constructor
		Employee e1 = new Employee();
		e1.eid = 63;
		e1.ename = "SKY";
		e1.eage = 34;
		e1.ePhone = 9999999999L;
		e1.show();

	}

}
