package com.langfundamentals.constructors;

class Vehicle {
	String model;
	String brand;
	String color;
	double price;

	public Vehicle() {
		System.out.println("No arg constructor called from Vehicle class");
	}

	public Vehicle(String model, String brand, String color, double price) {
		System.out.println("Parameterized constructor called from Vehicle class");
		this.model = model;
		this.brand = brand;
		this.color = color;
		this.price = price;
	}

	void show() {
		System.out.println("*****************************");
		System.out.println("Model of the Car : " + model);
		System.out.println("Brand of the Car : " + brand);
		System.out.println("Color of the Car : " + color);
		System.out.println("Price of the Car : " + price);
	}

}

class Car extends Vehicle {

	Car() {
		
		System.out.println("No arg Constructor called from Car class ");
	}

	Car(String model, String brand, String color, double price) {
		this();
		//Constructor call must be the first statement in a constructor
//		super(model, brand, color, price);
		System.out.println("Parameterized constructor called from Car class");
	}

}

public class TestConstructorChainingDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started ");
//		Car c1 = new Car();
//		c1.show();

		Car c2 = new Car("Sonet", "KIA", "RED", 1200000.00);
		c2.show();

	}
}
