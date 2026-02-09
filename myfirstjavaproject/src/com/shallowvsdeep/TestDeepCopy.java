package com.shallowvsdeep;

class Employee {

	int sid;
	String sname;
	Address1 address1;

	public Employee(int sid, String sname, Address1 address1) {
		this.sid = sid;
		this.sname = sname;
		this.address1 = address1;
	}

	public Employee(Employee emp1) {
		this.sid = emp1.sid;
		this.sname = emp1.sname;
		this.address1 = new Address1(emp1.address1);
	}

}

class Address1 {

	String street;

	public Address1(String street) {
		this.street = street;
	}

	public Address1(Address1 address1) {
		this.street = address1.street;
	}

}

public class TestDeepCopy {

	public static void main(String[] args) {

		System.out.println("main method started !");
		Address1 address1 = new Address1("KPHB");
		Employee emp1 = new Employee(101, "Srikanth", address1);
		System.out.println(emp1.sname);
		System.out.println(emp1.address1.street);
		System.out.println("**********************");

		Employee emp2 = new Employee(emp1);
		System.out.println(emp2.sname);
		System.out.println(emp2.address1.street);
		System.out.println("**********************");

		System.out.println("After update : ************");
		emp2.address1.street = "Pragathi Nagar";
		System.out.println(emp1.sname);
		System.out.println(emp1.address1.street);
		System.out.println("**********************");
		System.out.println(emp2.sname);
		System.out.println(emp2.address1.street);
		System.out.println("**********************");

	}

}
