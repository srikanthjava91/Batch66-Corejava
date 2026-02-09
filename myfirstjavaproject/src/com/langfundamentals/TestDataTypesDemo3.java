package com.langfundamentals;

class Employee {
	String eid = "EMP123";
	String ename = "Srikanth";
	int age = 22;
	double empsal = 100000.00;
	Address address = new Address();;

}

class Address {
	String flatNo = "LIG-123";
	String plot = "LIG";
	String street = "KPHB";
	String city = "Hyderabad";
	long pincode = 500072;

}

public class TestDataTypesDemo3 {

	public static void main(String[] args) {
		Employee e = new Employee();
		System.out.println(e.eid);
		System.out.println(e.age);
		System.out.println(e.ename);
		System.out.println(e.empsal);
		System.out.println("Address Details : ***************");
		System.out.println(e.address.flatNo);
		System.out.println(e.address.plot);
		System.out.println(e.address.street);
		System.out.println(e.address.city);
		System.out.println(e.address.pincode);

	}

}
