package com.oops01;

class Vehicle {
	int max_speed = 120;

	void engineInfo() {
		System.out.println("150 CC");
	}

}

class Bike extends Vehicle {
	int max_speed = 100;

	void engineInfo() {
		System.out.println("120 CC");
	}

}

public class TestInhDemo2 {

	public static void main(String[] args) {
		Bike b = new Bike();
		System.out.println(b.max_speed);// 120
		b.engineInfo();

	}

}
