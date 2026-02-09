package com.shallowvsdeep;

class Student implements Cloneable {
	int id;
	String sname;

	Address address;

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public Student(int id, String sname, Address address) {
		super();
		this.id = id;
		this.sname = sname;
		this.address = address;
	}
}

class Address {

	String city;
	String street;

	public Address(String city, String street) {
		super();
		this.city = city;
		this.street = street;
	}
}

public class TestShallowDemo1 {

	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println("main method started ");

		Address address = new Address("HYD", "KPHB");
		Student s1 = new Student(101, "Srikanth", address);

		System.out.println(s1.sname);
		System.out.println(s1.address.street);
		System.out.println(s1.address.city);

		System.out.println("****************************");
		Student s2 = (Student) s1.clone();
		System.out.println(s2.sname);
		System.out.println(s2.address.street);
		System.out.println(s2.address.city);

		System.out.println("*****************Shallow is happening ****");
		s2.address.city = "Banglore";
		s2.address.street = "JP Nagar";

		System.out.println("After few seconds s1***********");
		System.out.println(s1.sname);
		System.out.println(s1.address.street);
		System.out.println(s1.address.city);

		System.out.println("After few seconds s2***********");
		System.out.println(s2.sname);
		System.out.println(s2.address.street);
		System.out.println(s2.address.city);

	}
}
