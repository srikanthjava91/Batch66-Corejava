package com.oops01;

public class Customer1 {
	int custId;
	String custName;

	@Override
	public String toString() {
		return "Customer1 [custId=" + custId + ", custName=" + custName + "]";
	}

	public static void main(String[] args) {
		System.out.println("main method starte d");
		Customer1 c1 = new Customer1();
		System.out.println(c1);
		System.out.println(c1.toString());
	}
}
