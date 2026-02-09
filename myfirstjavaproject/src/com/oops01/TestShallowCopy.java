package com.oops01;

class Customer implements Cloneable {
	int cid;
	String cname;

	Address address;

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public Customer(int cid, String cname, Address address) {
		this.cid = cid;
		this.cname = cname;
		this.address = address;
	}

}

class Address {
	String city;

	public Address(String city) {
		this.city = city;
	}

}

public class TestShallowCopy {

	public static void main(String[] args) throws CloneNotSupportedException {

		Address a1 = new Address("Hyderabad");
		Customer c1 = new Customer(1, "Susin", a1);

		System.out.println(c1.cname);
		System.out.println(c1.address.city);
		System.out.println("*****************");

		Customer c2 = (Customer) c1.clone();
		System.out.println(c2.cname);
		System.out.println(c2.address.city);
		System.out.println("*****************^^^^^^^^^^^^^^^^^^^");
		c2.address.city = "Kadapa";
		System.out.println(c1.cname);
		System.out.println(c1.address.city);
		System.out.println("^^^^^^^^^^^^^^^^^^^^");
		System.out.println(c2.cname);
		System.out.println(c2.address.city);
		
		

	}

}
