package com.javaintro;

public class Employee {

	int eid;
	String empname;

	@Override
	protected void finalize() {
		System.out.println("finalize method called !");
	}

	public static void main(String[] args) {
		System.out.println("main method started !");

		Employee emp1 = new Employee();
		Employee emp2 = new Employee();
		Employee emp3 = new Employee();
		
		emp1 = emp3;

//		emp3 = null;
//		emp1 = null;
//		emp2 = null;

		System.gc();

		// com.javaintro.Employee@372f7a8d
		System.out.println(emp1);// Address of the Object

		// com.javaintro.Employee@2f92e0f4
		// com.javaintro.Employee@372f7a8d
		System.out.println(emp2);

//		com.javaintro.Employee@28a418fc
//		com.javaintro.Employee@2f92e0f4
		System.out.println(emp3);

	}

}
