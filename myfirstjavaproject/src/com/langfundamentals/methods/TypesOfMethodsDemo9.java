package com.langfundamentals.methods;

class Employee {
	int eid = 1;
	String ename = "Rahul";
	int eage = 32;
	Address address = null;

	void getEmployDetails(Address address) {
		System.out.println(eid);
		System.out.println(ename);
		System.out.println(eage);
		System.out.println("Address Details*********** : ");
		System.out.println(address.flatno);
		System.out.println(address.plot);
		System.out.println(address.street);
		System.out.println(address.city);
		System.out.println(address.pincode);
	}

}

class Address {
	int flatno = 123;
	String plot = "LIG";
	String street = "Road number 2";
	String city = "HYD";
	long pincode = 50072;

}

public class TypesOfMethodsDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Employee e = new Employee();
		Address a = new Address();

		// Call by reference
		e.getEmployDetails(a);
	}
}
